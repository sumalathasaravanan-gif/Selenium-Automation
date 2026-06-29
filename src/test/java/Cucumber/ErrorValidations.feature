@tag



Feature: Error Validation

Error

Validation Run |

Debug

Profile

@ErrorValidations Run |

Debug

Profile

Scenario Outline: Negative testing of logging in Run Debug |

Profile

Given I landed on ecommerce page

When Logged in with username <name> and password <password>

Then "Incorrect email or password." message is displayed

Examples:

name password|

sumalathasaravanan307@gmail.com

Sligtedge@27|