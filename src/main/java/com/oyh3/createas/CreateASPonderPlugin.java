package com.oyh3.createas;

import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public class CreateASPonderPlugin implements PonderPlugin {
    private static final ResourceLocation RAILWAY_CASING =
            ResourceLocation.fromNamespaceAndPath("create", "railway_casing");

    @Override
    public String getModId() {
        return CreateAS.MODID;
    }

    @Override
    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        helper.forComponents(RAILWAY_CASING)
                .addStoryBoard("train_building_guide", CreateASPonderPlugin::trainBuildingGuide)
                .addStoryBoard("crn_integration_guide", CreateASPonderPlugin::crnIntegrationGuide);
    }

    private static void trainBuildingGuide(SceneBuilder scene, SceneBuildingUtil util) {
        scene.title("train_building_guide", "Building a Train");
        scene.configureBasePlate(0, 0, 9);
        scene.showBasePlate();
        scene.idle(10);

        Selection track = util.select().fromTo(0, 1, 3, 8, 1, 3);
        Selection station = util.select().position(4, 1, 1);
        Selection bogeys = util.select().position(2, 2, 3).add(util.select().position(6, 2, 3));
        Selection chassis = util.select().fromTo(2, 2, 2, 6, 2, 4)
                .substract(util.select().position(2, 2, 3))
                .substract(util.select().position(6, 2, 3));
        Selection topDeck = util.select().fromTo(2, 3, 2, 6, 3, 4);

        scene.world().showSection(track, Direction.DOWN);
        scene.idle(10);
        scene.world().showSection(station, Direction.DOWN);
        scene.overlay().showText(90)
                .text("Lay Tracks and place a Train Station beside the rail.")
                .pointAt(util.vector().topOf(4, 1, 1))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(100);

        scene.world().showSection(bogeys, Direction.DOWN);
        scene.overlay().showText(90)
                .text("Enter Create New Train mode at the Station and place Bogeys on the track.")
                .pointAt(util.vector().topOf(2, 2, 3))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(100);

        scene.world().showSection(chassis, Direction.DOWN);
        scene.overlay().showText(80)
                .text("Build the frame with Train Casing on top of the Bogeys.")
                .pointAt(util.vector().topOf(4, 2, 2))
                .placeNearTarget();
        scene.idle(90);

        scene.world().showSection(topDeck, Direction.DOWN);
        scene.overlay().showText(100)
                .text("Add Train Controls and a Seat facing the travel direction. Glue all blocks with Super Glue.")
                .pointAt(util.vector().topOf(6, 3, 3))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(110);

        scene.overlay().showText(100)
                .text("Add Controls facing the opposite way for two-way trains.")
                .pointAt(util.vector().topOf(2, 3, 3))
                .placeNearTarget();
        scene.idle(110);

        scene.overlay().showText(110)
                .text("Click Assemble Train at the Station, then give a driver a Train Schedule to automate.")
                .pointAt(util.vector().topOf(4, 1, 1))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(120);

        scene.markAsFinished();
    }

    private static void crnIntegrationGuide(SceneBuilder scene, SceneBuildingUtil util) {
        scene.title("crn_integration_guide", "Create Railways Navigator Setup");
        scene.configureBasePlate(0, 0, 9);
        scene.showBasePlate();
        scene.idle(10);

        Selection track = util.select().fromTo(0, 1, 4, 8, 1, 4);
        Selection platform = util.select().fromTo(1, 1, 2, 7, 1, 2);
        Selection stations = util.select().position(2, 1, 2).add(util.select().position(6, 1, 2));
        Selection link = util.select().position(2, 2, 2);
        Selection board = util.select().fromTo(2, 2, 1, 6, 3, 1);
        Selection train = util.select().fromTo(4, 2, 4, 6, 3, 4);

        scene.world().showSection(track, Direction.DOWN);
        scene.world().showSection(platform, Direction.DOWN);
        scene.idle(10);
        scene.world().showSection(stations, Direction.DOWN);
        scene.overlay().showText(100)
                .text("Name multi-platform stations with a shared prefix (e.g. Central_1, Central_2) to group via Central_*.")
                .pointAt(util.vector().topOf(2, 1, 2))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(110);

        scene.world().showSection(board, Direction.DOWN);
        scene.world().showSection(link, Direction.DOWN);
        scene.overlay().showText(100)
                .text("Place a Display Link on the Station and link it to CRN Advanced Displays.")
                .pointAt(util.vector().topOf(2, 2, 2))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(110);

        scene.overlay().showText(110)
                .text("Right-click the Display to choose Static, Platform, Destination, or Departure Board mode.")
                .pointAt(util.vector().centerOf(4, 3, 1))
                .placeNearTarget();
        scene.idle(120);

        scene.world().showSection(train, Direction.DOWN);
        scene.overlay().showText(110)
                .text("Important: let scheduled trains run at least 1 full loop + 1-2 stations so CRN records timings.")
                .pointAt(util.vector().topOf(5, 3, 4))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(120);

        scene.overlay().showText(110)
                .text("Assign Train Lines & colors in Schedules, blacklist freight trains, and check routes with the Navigator.")
                .pointAt(util.vector().centerOf(4, 2, 1))
                .placeNearTarget();
        scene.idle(120);

        scene.markAsFinished();
    }
}
