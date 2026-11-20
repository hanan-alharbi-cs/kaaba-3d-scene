# 3D Kaaba Scene | Interactive JavaFX 3D Environment

An interactive 3D visualization of the Kaaba and its surrounding environment, developed using Java and JavaFX.

The project recreates a night scene inspired by Masjid Al-Haram using 3D geometric objects, texture mapping, dynamic lighting, camera controls, and animated environmental effects.

Users can explore the scene through keyboard and mouse interactions, adjust the camera view, and toggle an animated rain particle system.

**My Role:** 3D Scene Development | JavaFX

**GitHub Repository:** [3D Kaaba Scene](https://github.com/hanan-alharbi-cs/kaaba-3d-scene)

---

## Project Overview

The project focuses on creating an interactive 3D environment that represents the Kaaba within a nighttime courtyard scene.

Using JavaFX 3D capabilities, the scene combines geometric modeling, image-based textures, lighting effects, and animation to create an immersive visualization.

The application also includes interactive camera movement and scene rotation, allowing users to explore the environment from different angles.

## Project Objectives

- Build a 3D representation of the Kaaba using JavaFX geometric primitives.
- Apply image textures to scene objects.
- Create a nighttime environment using ambient and point lighting.
- Implement interactive camera movement and zoom.
- Add animated environmental elements.
- Develop a toggleable rain particle system.
- Explore JavaFX 3D graphics, materials, transformations, and animation.

---

## Key Features

### 1. 3D Kaaba Modeling

The Kaaba is constructed using JavaFX 3D geometric objects.

The model includes:

- Main Kaaba body using a 3D box.
- Front panel with a separate texture.
- Top roof structure.
- Textured surfaces for visual detail.
- Rotation to adjust the model's orientation within the scene.

The implementation uses `Box` objects grouped together to form the main structure.

### 2. Texture Mapping

Image textures are applied to the 3D objects using JavaFX `PhongMaterial`.

The scene uses separate image resources for:

- Kaaba side faces.
- Kaaba front face.
- Ground tiles.
- Background wall.
- Left wall.
- Right wall.

The textures provide visual detail and help distinguish the different surfaces of the environment.

### 3. Nighttime Environment

The project creates a nighttime atmosphere through:

- Dark blue gradient sky.
- Ambient lighting.
- Point lighting around the Kaaba.
- Moonlight effects.
- Dynamic lighting color changes.

The scene uses JavaFX `AmbientLight` and `PointLight` objects to illuminate the environment.

### 4. Courtyard Environment

The surrounding environment includes:

- Textured ground surface.
- Background wall.
- Left and right side walls.
- Four lighting poles.
- Light heads represented by spheres.
- Open space around the Kaaba.

The environment is assembled using JavaFX 3D shapes and materials.

### 5. Animated Moon

A sphere represents the moon above the Kaaba.

The moon uses a bright material and a `TranslateTransition` animation to move gently up and down.

The animation runs continuously and reverses direction automatically.

### 6. Dynamic Lighting Effects

The scene includes animated lighting effects using JavaFX `Timeline` and `KeyFrame`.

The lighting animation changes:

- Kaaba point light color.
- Moon point light color.
- Ambient light intensity and color.

The animation uses automatic reverse and continuous cycles to create a subtle pulsing effect.

### 7. Rain Particle System

The project includes a toggleable rain particle system as an additional animation feature.

The implementation creates 200 rain particles using thin JavaFX cylinders.

Each particle has:

- Random horizontal position.
- Random depth position.
- Random starting height.
- Semi-transparent blue material.
- Individual falling animation.
- Random animation duration and delay.

Rain can be enabled or disabled through keyboard interaction.

### 8. Interactive Camera Controls

Users can explore the 3D scene through keyboard and mouse interactions.

Available controls include:

- Camera movement.
- Zoom in and zoom out.
- Horizontal scene rotation.
- Mouse-controlled view rotation.
- Scroll-wheel zoom.
- Scene reset.

### 9. 3D Scene Rendering

The application uses:

- `PerspectiveCamera` for perspective-based viewing.
- `SceneAntialiasing.BALANCED` for smoother rendered edges.
- JavaFX 3D shapes and transformations.
- Material and lighting configurations.

---

## Application Controls

The scene supports the following keyboard and mouse controls:

| Input | Action |
|---|---|
| Up Arrow | Move camera upward |
| Down Arrow | Move camera downward |
| Left Arrow | Move camera left |
| Right Arrow | Move camera right |
| W | Zoom in |
| S | Zoom out |
| A | Rotate scene left |
| D | Rotate scene right |
| Mouse Drag | Rotate the scene view |
| Mouse Scroll | Zoom in or out |
| F | Toggle rain particle system |
| R | Reset camera and scene rotation |

---

## How It Works

The application builds the 3D environment through a sequence of scene construction and animation steps.

1. **World Creation:** Initializes the main JavaFX group that contains the scene objects.
2. **Material Creation:** Loads image textures and configures `PhongMaterial` instances.
3. **3D Object Construction:** Builds the Kaaba, courtyard, walls, poles, lamps, and moon using JavaFX geometric shapes.
4. **Lighting Setup:** Adds ambient and point lights to illuminate the scene.
5. **Camera Configuration:** Creates a perspective camera and defines its initial position and clipping distances.
6. **Scene Rendering:** Creates a 3D JavaFX scene with balanced antialiasing and a gradient sky background.
7. **Interactive Controls:** Registers keyboard, mouse-drag, and scroll events.
8. **Animation:** Starts the moon movement and dynamic lighting animations.
9. **Rain System:** Generates and animates rain particles when the user presses the `F` key.

---

## System Structure

The application uses JavaFX's scene graph architecture.

```mermaid
flowchart TD
    A["JavaFX Application"] --> B["World Group"]

    B --> C["3D Kaaba Model"]
    B --> D["Courtyard Environment"]
    B --> E["Lighting Poles"]
    B --> F["Moon"]
    B --> G["Lighting Sources"]
    B --> H["Rain Particle Group"]

    C --> I["Texture Mapping"]
    D --> I

    G --> J["Dynamic Lighting Animation"]
    F --> K["Moon Movement Animation"]
    H --> L["Particle Falling Animation"]

    M["Perspective Camera"] --> N["User Interaction"]

    N --> O["Keyboard Controls"]
    N --> P["Mouse Rotation"]
    N --> Q["Scroll Zoom"]

    O --> M
    P --> B
    Q --> M

    I --> R["Rendered 3D Scene"]
    J --> R
    K --> R
    L --> R
    M --> R
```

### 3D Modeling Layer

The main scene objects are created using JavaFX geometric primitives:

| JavaFX Class | Usage |
|---|---|
| `Box` | Kaaba, floor, walls, and roof |
| `Cylinder` | Lighting poles and rain particles |
| `Sphere` | Moon and lamp heads |
| `Group` | Organizing related scene objects |

### Materials and Textures

`PhongMaterial` is used to define surface appearance through diffuse maps, diffuse colors, and specular colors.

Image resources are loaded using JavaFX `Image` and applied to scene objects using `setDiffuseMap()`.

### Camera and Transformations

The application uses `PerspectiveCamera` to provide a perspective view of the 3D environment.

Camera positioning and scene transformations support:

- Translation along the X, Y, and Z axes.
- Rotation around the X and Y axes.
- Zoom through camera movement.
- View changes through mouse interaction.

### Animation Layer

JavaFX animation classes control the movement and environmental effects.

| JavaFX Class | Usage |
|---|---|
| `TranslateTransition` | Moon movement and rain particle falling |
| `Timeline` | Dynamic lighting animation |
| `KeyFrame` | Defining lighting animation states |
| `KeyValue` | Changing light properties over time |
| `Duration` | Defining animation timing |
| `Animation` | Continuous and automatic reverse cycles |

---

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java |
| 3D Graphics Framework | JavaFX |
| 3D Modeling | JavaFX Box, Sphere, Cylinder |
| Materials & Textures | PhongMaterial, Image |
| Camera | PerspectiveCamera |
| Lighting | AmbientLight, PointLight |
| Animation | TranslateTransition, Timeline, KeyFrame, KeyValue |
| Transformations | Rotate, Translate |
| User Interaction | JavaFX Keyboard, Mouse, Scroll Events |
| Randomization | Java Random |

---

## Project Structure

```text
kaaba-3d-scene/
│
├── KaabaScene.java
│
├── bg.png
├── face1.jpg
├── faces.jpg
├── ground_tiles.png
├── left.png
├── right.png
│
├── README.md
└── LICENSE
```

### Main Source File

`KaabaScene.java`

Contains the main JavaFX application, including:

- 3D scene construction.
- Kaaba modeling.
- Texture and material configuration.
- Lighting setup.
- Camera initialization.
- Keyboard and mouse controls.
- Moon animation.
- Dynamic lighting animation.
- Rain particle generation and interaction.

### Image Resources

| File | Purpose |
|---|---|
| `bg.png` | Background wall texture |
| `face1.jpg` | Kaaba front-face texture |
| `faces.jpg` | Kaaba side-face texture |
| `ground_tiles.png` | Courtyard floor texture |
| `left.png` | Left wall texture |
| `right.png` | Right wall texture |

---

## Getting Started

The project is implemented using Java and JavaFX.

### Prerequisites

Make sure you have:

- Java Development Kit (JDK).
- JavaFX SDK compatible with your JDK.
- A Java IDE such as IntelliJ IDEA, Eclipse, or NetBeans.
- JavaFX graphics support configured in your development environment.

### 1. Clone the Repository

```bash
git clone https://github.com/hanan-alharbi-cs/kaaba-3d-scene.git

cd kaaba-3d-scene
```

### 2. Configure JavaFX

Configure the JavaFX SDK in your IDE or Java project.

The application uses JavaFX graphics and animation APIs, including:

- JavaFX Application.
- Scene and Group.
- 3D Shapes.
- Materials and Images.
- Camera.
- Lighting.
- Animations.
- Keyboard and Mouse Events.

### 3. Configure Image Resources

The Java source loads its textures using resource paths such as:

```java
getClass().getResourceAsStream("/img/ground_tiles.png")
```

Make sure the image files are available in the application's classpath under an `img` resource directory.

The repository currently stores the image files in its root directory. For the resource paths in the source code to work unchanged, organize the resources as follows:

```text
src/
└── main/
    └── resources/
        └── img/
            ├── bg.png
            ├── face1.jpg
            ├── faces.jpg
            ├── ground_tiles.png
            ├── left.png
            └── right.png
```

Alternatively, adjust the image-loading paths in the Java source to match your chosen project resource layout.

### 4. Configure the Main Class

The application entry point is:

```java
kaabanightscene3d.KaabaScene
```

Configure the JavaFX project to use this class as its main application class.

### 5. Run the Application

Build and run the project through your configured Java IDE after setting up JavaFX and the required image resources.

The application opens a JavaFX window with an initial scene size of 1100 × 600 pixels.

---

## Implementation Details

### Scene Dimensions

The initial JavaFX scene dimensions are:

| Property | Value |
|---|---:|
| Window Width | 1100 pixels |
| Window Height | 600 pixels |
| Rain Particle Count | 200 |
| Kaaba Width | 150 |
| Kaaba Height | 180 |
| Kaaba Depth | 150 |
| Ground Size | 800 × 800 |

### Camera Configuration

The application uses a `PerspectiveCamera` with:

- Near clipping distance: `1`
- Far clipping distance: `5000`
- Initial Z position: `-600`

The camera can be moved and zoomed through keyboard and scroll interactions.

### Rain Particle Configuration

The rain system generates 200 cylindrical particles.

Each particle receives a randomly generated position, falling duration, and animation delay.

The falling animation uses `TranslateTransition` and repeats indefinitely while the rain system is active.

### Moon and Lighting Animations

The moon uses an 8-second vertical movement cycle with automatic reverse.

The lighting animation uses a 4-second timeline cycle to change the colors of the ambient and point light sources.

Both animations are configured to repeat continuously.

---

## Limitations & Considerations

- The scene is a JavaFX-based 3D visualization and is not a photorealistic architectural model.
- The Kaaba and surrounding environment are constructed from basic geometric primitives.
- Visual appearance depends on the supplied texture images and JavaFX rendering capabilities.
- The project does not currently include a Maven or Gradle build configuration.
- JavaFX must be configured separately in the development environment.
- Image resources must be available at the classpath paths used by the application.
- The source currently contains an import statement for `newpackage1.*`, but that package is not included in the repository. Verify whether it is required or remove the unused import before building the project.

---

## Future Improvements

- Improve the geometric details of the Kaaba and surrounding environment.
- Add more detailed architectural elements.
- Improve texture resolution and surface appearance.
- Enhance lighting and shadow effects.
- Add more environmental particle effects.
- Improve camera controls and navigation.
- Organize the project using a standard Maven or Gradle structure.
- Add screenshots and a recorded walkthrough of the application.

---

## License

This project is licensed under the MIT License.

See the [LICENSE](LICENSE) file for details.

---

## Project Links

- **GitHub Repository:** [3D Kaaba Scene](https://github.com/hanan-alharbi-cs/kaaba-3d-scene)

---

**3D Kaaba Scene — Exploring 3D Graphics, Lighting, Textures, and Interactive Animation with JavaFX.**
