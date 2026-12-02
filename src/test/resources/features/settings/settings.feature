@settings
Feature: Student Settings API Tests

  Background:
    * url baseUrl
    * def settingsEndpoint = '/api/settings'

  @smoke
  Scenario: Get default settings and update student settings
    * def userId = Math.floor(Math.random() * 100000) + 50000

    Given path settingsEndpoint, 'user', userId
    When method get
    Then status 200
    And match response.id == '#number'
    And match response.userId == userId
    And match response.theme == '#string'

    * def payload = read('classpath:testdata/update-settings-request.json')

    Given path settingsEndpoint, 'user', userId
    And request payload
    When method put
    Then status 200
    And match response.userId == userId
    And match response.theme == payload.theme
    And match response.avatar == payload.avatar
    And match response.voiceGuidanceEnabled == payload.voiceGuidanceEnabled
    And match response.ambientMusicEnabled == payload.ambientMusicEnabled
    And match response.missionRemindersEnabled == payload.missionRemindersEnabled

  Scenario: Reject invalid theme value
    * def userId = Math.floor(Math.random() * 100000) + 60000

    Given path settingsEndpoint, 'user', userId
    And request { theme: 'invalid-theme' }
    When method put
    Then status 400
