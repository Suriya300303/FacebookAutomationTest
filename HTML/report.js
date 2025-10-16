$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("C:/Users/Suriya16/eclipse-workspace/Cucumber/src/test/resources/createaccount.feature");
formatter.feature({
  "name": "To Create Facebook account",
  "description": "",
  "keyword": "Feature",
  "tags": [
    {
      "name": "@feature1"
    }
  ]
});
formatter.scenario({
  "name": "To create valid facebook account",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@feature1"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To launch the chrome application",
  "keyword": "Given "
});
formatter.match({
  "location": "CreateAccount.to_launch_the_chrome_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To give facebook site application",
  "keyword": "When "
});
formatter.match({
  "location": "CreateAccount.to_give_facebook_site_application()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To click the create account button",
  "keyword": "And "
});
formatter.match({
  "location": "CreateAccount.to_click_the_create_account_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To enter the firstname",
  "rows": [
    {
      "cells": [
        "Suriya",
        "Mohan",
        "samrt"
      ]
    }
  ],
  "keyword": "And "
});
formatter.match({
  "location": "CreateAccount.to_enter_the_firstname(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To enter the lastname",
  "rows": [
    {
      "cells": [
        "Sarath",
        "Vinoth",
        "Thiru"
      ]
    },
    {
      "cells": [
        "Akash",
        "Durai",
        "Narender"
      ]
    }
  ],
  "keyword": "And "
});
formatter.match({
  "location": "CreateAccount.to_enter_the_lastname(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To fill the phone number",
  "rows": [
    {
      "cells": [
        "facebook",
        "5678976534"
      ]
    },
    {
      "cells": [
        "insta",
        "3456345678"
      ]
    },
    {
      "cells": [
        "whatsapp",
        "1234567890"
      ]
    }
  ],
  "keyword": "And "
});
formatter.match({
  "location": "CreateAccount.to_fill_the_phone_number(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To fill the new password",
  "rows": [
    {
      "cells": [
        "data1",
        "data2",
        "data3766"
      ]
    },
    {
      "cells": [
        "asd",
        "0890",
        "gfd@ertyu"
      ]
    },
    {
      "cells": [
        "fgh",
        "8765",
        "suriya@211"
      ]
    }
  ],
  "keyword": "And "
});
formatter.match({
  "location": "CreateAccount.to_fill_the_new_password(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Close all tabs",
  "keyword": "Then "
});
formatter.match({
  "location": "CreateAccount.close_all_tabs()"
});
formatter.result({
  "status": "passed"
});
formatter.uri("C:/Users/Suriya16/eclipse-workspace/Cucumber/src/test/resources/facebook.feature");
formatter.feature({
  "name": "To login Facebook Application",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "To  login Valid user name and user password",
  "description": "",
  "keyword": "Scenario"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "To Configure browser",
  "keyword": "Given "
});
formatter.match({
  "location": "Facebook.to_configure_browser()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To open facebook login page",
  "keyword": "When "
});
formatter.match({
  "location": "Facebook.to_open_facebook_login_page()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "To pass valid username and valid userpassword",
  "keyword": "And "
});
formatter.match({
  "location": "Facebook.to_pass_valid_username_and_valid_userpassword()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "to click login submit button",
  "keyword": "And "
});
formatter.match({
  "location": "Facebook.to_click_login_submit_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "close page",
  "keyword": "Then "
});
formatter.match({
  "location": "Facebook.close_page()"
});
formatter.result({
  "status": "passed"
});
});