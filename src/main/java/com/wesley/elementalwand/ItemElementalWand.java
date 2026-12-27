package com.wesley.elementalwand;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemElementalWand extends Item {
    public ItemElementalWand() {
        setUnlocalizedName("elemental_wand");
        setTextureName("elementalwand:elemental_wand");
        setCreativeTab(CreativeTabs.tabCombat);
        setMaxStackSize(1);
    }

    public static NBTTagCompound tag(ItemStack stack) {
        if (!stack.hasTagCompound()) stack.setTagCompound(new NBTTagCompound());
        return stack.getTagCompound();
    }

    public static int getElement(ItemStack stack) { return tag(stack).getInteger("Element"); }
    public static int getSkill(ItemStack stack) { return tag(stack).getInteger("Skill"); }
    public static void setElement(ItemStack stack, int e) { tag(stack).setInteger("Element", e); }
    public static void setSkill(ItemStack stack, int s) { tag(stack).setInteger("Skill", s); }

    @Override
    public int getColorFromItemStack(ItemStack stack, int pass) {
        return Element.byIndex(getElement(stack)).color;
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void addInformation(ItemStack stack, EntityPlayer player, List list, boolean adv) {
        Element e = Element.byIndex(getElement(stack));
        list.add("Element: " + e.displayName);
        list.add("Skill: " + e.skills[getSkill(stack) % 10]);
        list.add("Hold R: element wheel");
        list.add("Press G: next skill");
    }

    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (world.isRemote) return stack;
        long now = world.getTotalWorldTime();
        if (now - tag(stack).getLong("Cooldown") < 10) return stack;
        tag(stack).setLong("Cooldown", now);

        Element e = Element.byIndex(getElement(stack));
        int skill = getSkill(stack) % 10;
        double power = 1.0 + skill * 0.5;
        double radius = 2.0 + skill * 0.7;

        Vec3 start = Vec3.createVectorHelper(player.posX, player.posY + player.getEyeHeight(), player.posZ);
        Vec3 look = player.getLookVec();
        Vec3 end = start.addVector(look.xCoord * 40, look.yCoord * 40, look.zCoord * 40);
        MovingObjectPosition hit = world.rayTraceBlocks(start, end);
        double tx, ty, tz;
        if (hit != null) {
            tx = hit.blockX + 0.5; ty = hit.blockY + 1.0; tz = hit.blockZ + 0.5;
        } else {
            tx = end.xCoord; ty = end.yCoord; tz = end.zCoord;
        }

        List<Entity> targets = world.getEntitiesWithinAABBExcludingEntity(player,
            AxisAlignedBB.getBoundingBox(tx - radius, ty - radius, tz - radius,
                                         tx + radius, ty + radius, tz + radius));

        switch (e) {
            case FIRE:
                world.createExplosion(player, tx, ty, tz, (float) (0.8 + skill * 0.25), true);
                for (Entity t : targets) {
                    t.setFire(3 + skill);
                    if (t instanceof EntityLivingBase)
                        ((EntityLivingBase) t).attackEntityFrom(DamageSource.inFire, (float) (4 * power));
                }
                break;
            case ICE:
                for (int x = (int) -radius; x <= radius; x++)
                for (int z = (int) -radius; z <= radius; z++) {
                    int bx = (int) tx + x, by = (int) ty - 1, bz = (int) tz + z;
                    if (world.getBlock(bx, by, bz).getMaterial() == Material.water)
                        world.setBlock(bx, by, bz, Blocks.ice);
                }
                for (Entity t : targets) {
                    if (t instanceof EntityLivingBase) {
                        EntityLivingBase l = (EntityLivingBase) t;
                        l.attackEntityFrom(DamageSource.magic, (float) (4 * power));
                        l.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 60 + skill * 20, 1 + skill / 3));
                    }
                }
                break;
            case LIGHTNING:
                int bolts = 1 + skill / 2;
                for (int i = 0; i < bolts; i++) {
                    double ox = (world.rand.nextDouble() - 0.5) * radius * 2;
                    double oz = (world.rand.nextDouble() - 0.5) * radius * 2;
                    world.addWeatherEffect(new EntityLightningBolt(world, tx + ox, ty, tz + oz));
                }
                for (Entity t : targets) {
                    if (t instanceof EntityLivingBase)
                        ((EntityLivingBase) t).attackEntityFrom(DamageSource.magic, (float) (6 * power));
                }
                break;
            case EARTH:
                int h = 2 + skill;
                for (int i = 0; i < h; i++)
                    world.setBlock((int) tx, (int) ty + i, (int) tz, Blocks.cobblestone);
                for (Entity t : targets) {
                    t.motionY += 0.6 + skill * 0.1;
                    if (t instanceof EntityLivingBase)
                        ((EntityLivingBase) t).attackEntityFrom(DamageSource.magic, (float) (5 * power));
                }
                break;
            case WIND:
                for (Entity t : targets) {
                    double dx = t.posX - tx, dz = t.posZ - tz;
                    double len = Math.max(0.1, Math.sqrt(dx * dx + dz * dz));
                    t.motionX += dx / len * (0.8 + skill * 0.2);
                    t.motionZ += dz / len * (0.8 + skill * 0.2);
                    t.motionY += 0.5 + skill * 0.08;
                    if (t instanceof EntityLivingBase)
                        ((EntityLivingBase) t).attackEntityFrom(DamageSource.magic, (float) (3 * power));
                }
                if (skill >= 3) {
                    player.motionY = 0.8 + skill * 0.07;
                    player.fallDistance = 0;
                }
                break;
        }
        player.addChatMessage(new ChatComponentText(e.displayName + ": " + e.skills[skill]));
        return stack;
    }
}
