package Hooks;

import io.cucumber.java.Before;
import stepDefinations.AddPlaceSteps;

public class Hook {
    @Before("@DeletePlace")
    public void beforeScenario() throws Exception {
        AddPlaceSteps add = new AddPlaceSteps();
        if (AddPlaceSteps.place_id == null) {
            add.add_place_payload("jitu", "Hindi", "Asia");
            add.user_calls_with_http_request("addPlaceAPI", "POST");
            add.verify_place_id_created_maps_to_using("jitu", "getPlaceAPI");
        }
    }
}
