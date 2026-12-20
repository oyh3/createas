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
        Selection clock = util.select().position(7, 2, 2);
        Selection board = util.select().fromTo(2, 2, 1, 6, 3, 1);
        Selection train = util.select().fromTo(4, 2, 4, 6, 3, 4);
        Selection trainDisplay = util.select().position(5, 3, 5);

        scene.world().showSection(track, Direction.DOWN);
        scene.world().showSection(platform, Direction.DOWN);
        scene.idle(10);
        scene.world().showSection(stations, Direction.DOWN);
        scene.overlay().showText(110)
                .text("Name multi-platform stations consistently, then group them under Station Tags in Navigator Global Settings.")
                .pointAt(util.vector().topOf(2, 1, 2))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(120);

        scene.world().showSection(board, Direction.DOWN);
        scene.world().showSection(clock, Direction.DOWN);
        scene.world().showSection(link, Direction.DOWN);
        scene.overlay().showText(110)
                .text("Place a Display Link on the Station and link it to an Advanced Display Block (plus a Train Station Clock).")
                .pointAt(util.vector().topOf(2, 2, 2))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(120);

        scene.overlay().showText(110)
                .text("Right-click the Advanced Display with a Wrench to open settings and pick Platform Display or Departure mode.")
                .pointAt(util.vector().centerOf(4, 3, 1))
                .placeNearTarget();
        scene.idle(120);

        scene.world().showSection(train, Direction.DOWN);
        scene.world().showSection(trainDisplay, Direction.SOUTH);
        scene.overlay().showText(110)
                .text("Mount an Advanced Display on the train and set its type to Train Destination or Passenger Information.")
                .pointAt(util.vector().centerOf(5, 3, 5))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(120);

        scene.overlay().showText(120)
                .text("Let scheduled trains run at least 1 full loop + 1-2 stations so CRN records timings for boards & Navigator.")
                .pointAt(util.vector().topOf(5, 3, 4))
                .placeNearTarget()
                .attachKeyFrame();
        scene.idle(130);

        scene.overlay().showText(120)
                .text("Use Train Blacklist and Station Blacklist in Global Settings to hide freight trains from route suggestions.")
                .pointAt(util.vector().centerOf(7, 2, 2))
                .placeNearTarget();
        scene.idle(130);

        scene.markAsFinished();
    }
}
