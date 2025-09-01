Feature: Validation of Place API
@AddPlace
  Scenario Outline: Verify if Place is successfully added using AddPlaceAPI
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When user calls "addPlaceAPI" with "POST" http request
    Then the API call is successful with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created maps to "<name>" using "getPlaceAPI"

    Examples:
      | name    | language | address            |
      | AAhouse | English  | World Cross Center |
     # | BBhouse | French   | Sea Cross Center   |

@DeletePlace
  Scenario: Verify if delete place functionality is working
    Given DeletePlace payload
    When user calls "deletePlaceAPI" with "POST" http request
    Then the API call is successful with status code 200
    And "status" in response body is "OK"