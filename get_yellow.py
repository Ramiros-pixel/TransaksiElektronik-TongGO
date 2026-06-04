from PIL import Image
import os
import glob

def extract_dominant_yellow(image_path):
    img = Image.open(image_path)
    img = img.convert('RGB')
    
    # Resize to speed up
    img.thumbnail((200, 200))
    
    yellow_pixels = []
    
    for count, (r, g, b) in img.getcolors(img.width * img.height):
        # A pixel is "yellow" if Red and Green are high, and Blue is low
        if r > 150 and g > 120 and b < 100 and r > b + 50 and g > b + 50:
            yellow_pixels.append((count, r, g, b))
            
    if not yellow_pixels:
        return None
        
    # Sort by count (dominant)
    yellow_pixels.sort(reverse=True, key=lambda x: x[0])
    
    # Return the most frequent yellow
    _, r, g, b = yellow_pixels[0]
    return f"#{r:02x}{g:02x}{b:02x}"

files = glob.glob(r'c:\project-pmwbjt\TransaksiElektronik-TongGO\foto\*.jpg')
for f in files:
    yellow = extract_dominant_yellow(f)
    print(f"{os.path.basename(f)}: {yellow}")
