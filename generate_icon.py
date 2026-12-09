from pathlib import Path
from PIL import Image, ImageDraw


def main() -> None:
    size = 512
    img = Image.new("RGBA", (size, size), (18, 22, 30, 255))
    draw = ImageDraw.Draw(img)

    # Rounded outer frame
    frame_margin = 28
    draw.rounded_rectangle(
        [frame_margin, frame_margin, size - frame_margin, size - frame_margin],
        radius=72,
        fill=(28, 34, 46, 255),
        outline=(64, 78, 102, 255),
        width=8,
    )

    # Top handle loop
    draw.rounded_rectangle(
        [206, 104, 306, 168],
        radius=28,
        outline=(217, 155, 56, 255),
        width=20,
    )

    # Backpack main body
    draw.rounded_rectangle(
        [136, 148, 376, 396],
        radius=44,
        fill=(217, 155, 56, 255),
    )

    # Lower pocket panel
    draw.rounded_rectangle(
        [164, 276, 348, 372],
        radius=22,
        fill=(182, 122, 34, 255),
    )

    # Top flap
    draw.rounded_rectangle(
        [132, 144, 380, 256],
        radius=36,
        fill=(242, 184, 84, 255),
    )

    # Center clasp
    draw.rounded_rectangle(
        [232, 224, 280, 286],
        radius=12,
        fill=(38, 46, 62, 255),
    )
    draw.rounded_rectangle(
        [244, 240, 268, 270],
        radius=6,
        fill=(242, 184, 84, 255),
    )

    output_path = Path(__file__).resolve().parent / "icon.png"
    img.save(output_path, "PNG")


if __name__ == "__main__":
    main()
