package kaabanightscene3d;

import newpackage1.*;
import javafx.application.Application;
import javafx.stage.Stage;              // For Stage class
import javafx.scene.*;                 // For Scene, Group, Camera, Light, Node
import javafx.scene.input.*;           // For KeyEvent, MouseEvent, ScrollEvent
import javafx.scene.paint.*;           // For Color, PhongMaterial, LinearGradient
import javafx.scene.shape.*;           // For Box, Sphere, Cylinder
import javafx.scene.transform.*;       // For Rotate
import javafx.scene.image.*;           // For Image
import javafx.animation.*;             // For Animation, Timeline, TranslateTransition, KeyFrame, KeyValue
import javafx.util.Duration;           // For Duration
import java.util.Random;              // For random rain particles

public class KaabaScene extends Application {

    // Window size (same pattern as labs)
    private static final int WIDTH = 1100;
    private static final int HEIGHT = 600;

    // Number of rain particles (for bonus task)
    private static final int NUM_RAIN_PARTICLES = 200;

    // Mouse rotation tracking variables (same style as lab)
    private double mouseX, mouseY;
    private double angleX = 0;
    private double angleY = 0;
    private boolean rainEnabled = false;
    private Group rainGroup = new Group();
     // Rain material (slightly transparent blue)
    PhongMaterial rainMaterial = new PhongMaterial();
    
    @Override
    public void start(Stage primaryStage) {

        // =========================
        // 1. Create world container
        // =========================
        Group world = new Group();

        // =============================
        // 2. Create materials (textures)
        // =============================

        // Ground tiles texture
        PhongMaterial groundMaterial = new PhongMaterial();
        groundMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/ground_tiles.png")));

        // Kaaba side faces texture (3 faces)
        PhongMaterial kaabaSidesMaterial = new PhongMaterial();
        kaabaSidesMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/faces.jpg")));

        // Kaaba front face texture (door side)
        PhongMaterial kaabaFrontMaterial = new PhongMaterial();
        kaabaFrontMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/face1.jpg")));

        // Moon material (bright white)
        PhongMaterial moonMaterial = new PhongMaterial();
        moonMaterial.setDiffuseColor(Color.WHITE);
        moonMaterial.setSpecularColor(Color.WHITE);

        // Back wall material (center background)
        PhongMaterial backWallMaterial = new PhongMaterial();
        backWallMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/bg.png")));
        backWallMaterial.setSpecularColor(Color.WHITE);

        // Left wall material
        PhongMaterial leftWallMaterial = new PhongMaterial();
        leftWallMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/left.png")));
        leftWallMaterial.setSpecularColor(Color.WHITE);

        // Right wall material
        PhongMaterial rightWallMaterial = new PhongMaterial();
        rightWallMaterial.setDiffuseMap(new Image(
                getClass().getResourceAsStream("/img/right.png")));
        rightWallMaterial.setSpecularColor(Color.WHITE);

        // Pole material
        PhongMaterial poleMaterial = new PhongMaterial();
        poleMaterial.setDiffuseColor(Color.SILVER);
        poleMaterial.setSpecularColor(Color.WHITE);

        // Kaaba roof (white)
        PhongMaterial roofMaterial = new PhongMaterial();
        roofMaterial.setDiffuseColor(Color.WHITE);
        roofMaterial.setSpecularColor(Color.WHITE);

        
        rainMaterial.setDiffuseColor(Color.color(0.6, 0.7, 1.0, 0.6));
        rainMaterial.setSpecularColor(Color.WHITE);
        
        // ======================
        // 3. Create scene objects
        // ======================

        // ---- Ground (courtyard tiles) ----
        Box ground = new Box(800, 5, 800);           // Large flat box as floor
        ground.setMaterial(groundMaterial);
        ground.setTranslateY(100);                   // Move floor slightly down

        // ---- Kaaba (group of 3 boxes: body + front + roof) ----
        Group kaaba = new Group();

        double kaabaWidth = 150;
        double kaabaHeight = 180;
        double kaabaDepth = 150;

        // Main Kaaba box (all 4 faces use faces.jpg)
        Box kaabaBody = new Box(kaabaWidth, kaabaHeight, kaabaDepth);
        kaabaBody.setMaterial(kaabaSidesMaterial);

        // Thin front panel box with face1.jpg to override the front side visually
        Box kaabaFrontPanel = new Box(kaabaWidth + 0.5, kaabaHeight + 0.5, 2);
        kaabaFrontPanel.setMaterial(kaabaFrontMaterial);
        // Move the panel just in front of the main box front face
        kaabaFrontPanel.setTranslateZ(-kaabaDepth / 2.0 + 1);

        // White roof on top of Kaaba
        Box kaabaRoof = new Box(kaabaWidth, 5, kaabaDepth);
        kaabaRoof.setMaterial(roofMaterial);
        // Position roof just above the top of the main body
        kaabaRoof.setTranslateY(-kaabaHeight / 2.0 - 2.5);

        kaaba.getChildren().addAll(kaabaBody, kaabaFrontPanel, kaabaRoof);
        // Lift Kaaba so it sits on the ground
        kaaba.setTranslateY(100 - kaabaHeight / 2.0);   // Ground Y is 100
        kaaba.setRotationAxis(Rotate.Y_AXIS);
        kaaba.setRotate(-20);

        // ---- Mosque back wall (center background) ----
        Box backWall = new Box(800, 400, 10);
        backWall.setMaterial(backWallMaterial);
        backWall.setTranslateY(-100);     // Around center vertically
        backWall.setTranslateZ(400);      // Behind Kaaba

        // ---- Left and Right walls (half height of back wall) ----
        // height = 400 / 2 = 200
        Box leftWall = new Box(10, 200, 800);
        leftWall.setMaterial(leftWallMaterial);
        leftWall.setTranslateX(-400);     // Left side
        leftWall.setTranslateY(0);        // Centered vertically
        leftWall.setTranslateZ(0);

        Box rightWall = new Box(10, 200, 800);
        rightWall.setMaterial(rightWallMaterial);
        rightWall.setTranslateX(400);     // Right side
        rightWall.setTranslateY(0);
        rightWall.setTranslateZ(0);

        // ---- Light poles around Kaaba (cylinders + small spheres) ----
        Group polesGroup = new Group();
        double poleRadius = 3;
        double poleHeight = 100;

        // Positions for 4 poles at corners of the courtyard
        double[][] polePositions = {
                { -250, 100 - poleHeight / 2.0, -250 },
                {  250, 100 - poleHeight / 2.0, -250 },
                { -250, 100 - poleHeight / 2.0,  250 },
                {  250, 100 - poleHeight / 2.0,  250 }
        };

        for (double[] p : polePositions) {
            Cylinder pole = new Cylinder(poleRadius, poleHeight);
            pole.setMaterial(poleMaterial);
            pole.setTranslateX(p[0]);
            pole.setTranslateY(p[1]);
            pole.setTranslateZ(p[2]);

            Sphere lampHead = new Sphere(8);
            lampHead.setMaterial(moonMaterial);
            lampHead.setTranslateX(p[0]);
            lampHead.setTranslateY(p[1] - poleHeight / 2.0 - 10);
            lampHead.setTranslateZ(p[2]);

            polesGroup.getChildren().addAll(pole, lampHead);
        }

        // ---- Full Moon (simple glowing sphere) ----
        Sphere moon = new Sphere(30);
        PhongMaterial outerMat = new PhongMaterial(Color.rgb(247, 247, 79));
        moon.setMaterial(outerMat);

        // Position moon above Kaaba
        moon.setTranslateX(-200);
        moon.setTranslateY(-300);
        moon.setTranslateZ(400);

        // =================
        // 4. Add lights
        // =================

        // Ambient light (soft bluish night)
        AmbientLight ambientLight = new AmbientLight(Color.color(0.1, 0.1, 0.2));

        // Main point light coming from above/behind Kaaba
        PointLight kaabaLight = new PointLight(Color.rgb(255, 255, 255));
        kaabaLight.setTranslateX(0);
        kaabaLight.setTranslateY(-150);
        kaabaLight.setTranslateZ(-200);

        // Optional light near the moon for extra glow
        PointLight moonLight = new PointLight(Color.rgb(220, 220, 255));
        moonLight.setTranslateX(0);
        moonLight.setTranslateY(-250);
        moonLight.setTranslateZ(200);


        // Add everything to world group
        world.getChildren().addAll(
                ground,
                backWall,
                leftWall,
                rightWall,
                kaaba,
                polesGroup,
                moon,
                rainGroup,
                ambientLight,
                kaabaLight,
                moonLight
        );
        world.setTranslateY(50);
        world.setTranslateZ(200);
        // ======================================
        // 5. Create root group & background sky
        // ======================================

        Group root = new Group();
        root.getChildren().add(world);
        
        // Nice gradient for night sky (top dark blue, bottom warm)
        Paint skyGradient = new LinearGradient(
                0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.rgb(5, 10, 25)),      // Deep navy
                new Stop(0.7, Color.rgb(20, 25, 60)),
                new Stop(1.0, Color.rgb(60, 40, 50))      // Warm near horizon
        );

        // =====================
        // 6. Prepare camera
        // =====================
        Camera camera = new PerspectiveCamera(true); // Fixed eye at (0,0,0)
        camera.setNearClip(1);
        camera.setFarClip(5000);
        camera.setTranslateZ(-600);   // Pull back to see the whole scene
        camera.setTranslateY(0);
        camera.setTranslateX(0);

        // =====================
        // 7. Create scene
        // =====================
        Scene scene = new Scene(root, WIDTH, HEIGHT, true, SceneAntialiasing.BALANCED);
        scene.setCamera(camera);
        scene.setFill(skyGradient);

        // =====================
        // 8. Add user controls
        // =====================

        // Arrow keys = move camera; W/S = zoom; A/D = rotate world; R = reset
        addKeyboardControls(scene, camera, world);

        // Scroll wheel zoom (camera)
        addScrollZoom(scene, camera);

        // Mouse drag rotation (rotate world group)
        addMouseRotation(scene, world);

        // =====================
        // 9. Add animations
        // =====================
        addAnimations(moon, kaabaLight, moonLight, ambientLight);

        // =====================
        // 10. Show stage
        // =====================
        primaryStage.setTitle("Kaaba Night Scene - CS451 Mini Project (with Rain)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // -------------------------------------------------
    // BONUS TASK 2: Particle System for Rain
    // Each particle is a thin cylinder that falls from the sky,
    // with its own random position, speed, and delay.
    // -------------------------------------------------
    private void addRainParticles() {
        Random random = new Random();

        rainGroup.getChildren().clear(); // Clear old drops

        for (int i = 0; i < NUM_RAIN_PARTICLES; i++) {

            Cylinder drop = new Cylinder(0.8, 15);
            drop.setMaterial(new PhongMaterial(Color.color(0.6, 0.7, 1.0, 0.6)));

            double startX = -350 + random.nextDouble() * 700;
            double startZ = -350 + random.nextDouble() * 700;
            double startY = -300 - random.nextDouble() * 200;

            drop.setTranslateX(startX);
            drop.setTranslateZ(startZ);
            drop.setTranslateY(startY);

            TranslateTransition fall = new TranslateTransition(
                    Duration.seconds(0.8 + random.nextDouble() * 0.7), drop);
            fall.setFromY(startY);
            fall.setToY(130);
            fall.setCycleCount(Animation.INDEFINITE);
            fall.setAutoReverse(false);
            fall.setDelay(Duration.seconds(random.nextDouble() * 2.0));

            fall.play();

            rainGroup.getChildren().add(drop);
        }
    }

    private void stopRain() {
        // Stop all animations on drops
        for (Node drop : rainGroup.getChildren()) {
            if (drop.getTranslateY() != 0) {
                drop.getTransforms().clear();
            }
        }

        rainGroup.getChildren().clear();
        rainEnabled = false;
    }

    
    // -------------------------------------------------
    // Keyboard controls:
    //   - Arrow keys: move camera
    //   - W/S: zoom in/out (camera Z)
    //   - A/D: rotate world (around Y axis)
    //   - R: reset camera and world rotation
    // -------------------------------------------------
    private void addKeyboardControls(Scene scene, Camera camera, Group world) {
        scene.setOnKeyPressed((KeyEvent event) -> {
            switch (event.getCode()) {
                case UP:    // Move camera up
                    camera.setTranslateY(camera.getTranslateY() - 10);
                    break;
                case DOWN:  // Move camera down
                    camera.setTranslateY(camera.getTranslateY() + 10);
                    break;
                case LEFT:  // Move camera left
                    camera.setTranslateX(camera.getTranslateX() - 10);
                    break;
                case RIGHT: // Move camera right
                    camera.setTranslateX(camera.getTranslateX() + 10);
                    break;
                case W:     // Zoom in (move camera closer to scene center)
                    camera.setTranslateZ(camera.getTranslateZ() + 10);
                    break;
                case S:     // Zoom out
                    camera.setTranslateZ(camera.getTranslateZ() - 10);
                    break;
                case A:     // Rotate scene left (around Y axis)
                    world.getTransforms().add(new Rotate(-5, Rotate.Y_AXIS));
                    break;
                case D:     // Rotate scene right (around Y axis)
                    world.getTransforms().add(new Rotate(5, Rotate.Y_AXIS));
                    break;
                case F:
                    if (!rainEnabled) {
                        addRainParticles();   // Start rain
                        rainEnabled = true;
                    } else {
                        stopRain();           // Stop rain
                    }
                    break;
                case R:     // Reset scene (camera + rotation)
                    resetScene(camera, world);
                    stopRain();
                    break;
                default:
                    break;
            }
        });
    }

    // -------------------------------------------------
    // Reset camera and world transforms
    // -------------------------------------------------
    private void resetScene(Camera camera, Group world) {
        // Reset camera position
        camera.setTranslateX(0);
        camera.setTranslateY(0);
        camera.setTranslateZ(-600);

        // Reset rotation angles
        angleX = 0;
        angleY = 0;

        // Clear all transforms on world (identity)
        world.getTransforms().setAll();
    }

    // -------------------------------------------------
    // Scroll-controlled camera zoom (same style as lab)
    // -------------------------------------------------
    private void addScrollZoom(Scene scene, Camera camera) {
        scene.setOnScroll((ScrollEvent event) -> {
            double delta = event.getDeltaY() * 0.1; // smoother zoom
            camera.setTranslateZ(camera.getTranslateZ() + delta);
        });
    }

    // -------------------------------------------------
    // Mouse-controlled scene rotation (rotate world)
    // -------------------------------------------------
    private void addMouseRotation(Scene scene, Group world) {
        scene.setOnMousePressed(event -> {
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        scene.setOnMouseDragged(event -> {
            // Update angles based on mouse movement
            angleX += (event.getSceneY() - mouseY);
            angleY += (event.getSceneX() - mouseX);

            // Apply rotation transforms to the world group
            world.getTransforms().setAll(
                    new Rotate(angleX, Rotate.X_AXIS),
                    new Rotate(angleY, Rotate.Y_AXIS)
            );

            // Save last mouse position
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });
    }

    // -------------------------------------------------
    // Animations:
    //   - Moon node moves up & down (TranslateTransition)
    //   - Lights softly pulse (Timeline on light colors)
    // -------------------------------------------------
    private void addAnimations(Node moon,
                               PointLight kaabaLight,
                               PointLight moonLight,
                               AmbientLight ambientLight) {

        // Use current moon Y as center of movement
        double baseY = moon.getTranslateY();

        // Moon slow vertical movement (like a gentle float)
        TranslateTransition moonMotion = new TranslateTransition(Duration.seconds(8), moon);
        moonMotion.setFromY(baseY - 20);
        moonMotion.setToY(baseY + 20);
        moonMotion.setAutoReverse(true);
        moonMotion.setCycleCount(Animation.INDEFINITE);
        moonMotion.play();

        // Light pulsing animation (change color brightness over time)
        Timeline lightPulse = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(kaabaLight.colorProperty(), Color.rgb(210, 210, 220)),
                        new KeyValue(moonLight.colorProperty(), Color.rgb(180, 180, 240)),
                        new KeyValue(ambientLight.colorProperty(), Color.color(0.05, 0.05, 0.15))
                ),
                new KeyFrame(Duration.seconds(4),
                        new KeyValue(kaabaLight.colorProperty(), Color.rgb(255, 255, 255)),
                        new KeyValue(moonLight.colorProperty(), Color.rgb(230, 230, 255)),
                        new KeyValue(ambientLight.colorProperty(), Color.color(0.15, 0.15, 0.25))
                )
        );
        lightPulse.setAutoReverse(true);
        lightPulse.setCycleCount(Animation.INDEFINITE);
        lightPulse.play();
    }

    public static void main(String[] args) {
        launch(args); // Launch/start JavaFX application
    }
}
