import os
from PIL import Image

rows = [
"..............CC",
".............CCC",
"............CCCC",
"...........CCcCC",
"..........CCccC.",
".........CCCc...",
"........SS......",
".......SS.......",
"......SS........",
".....SS.........",
"....SS..........",
"...SS...........",
"..SS............",
".SS.............",
"SS..............",
"S...............",
]

colors = {
    'C': (255, 255, 255, 255),
    'c': (180, 180, 180, 255),
    'S': (139, 90, 43, 255),
}

img = Image.new('RGBA', (16, 16), (0, 0, 0, 0))
for y, row in enumerate(rows):
    for x, ch in enumerate(row):
        if ch in colors:
            img.putpixel((x, y), colors[ch])

path = 'src/main/resources/assets/elementalwand/textures/items'
os.makedirs(path, exist_ok=True)
img.save(os.path.join(path, 'elemental_wand.png'))
print('Texture generated')
