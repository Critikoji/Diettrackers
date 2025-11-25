# Requirements and Risk Assessment

*In this markdown document, list all of the requirements that you have identified for your product so far.*

# Requirements

*List several user stories (no more than 8) that describe the product requirements. For each user story that you include:*

* *Include a URL link to the Tuleap user-story issue.*
* *Paste in the Story Description and Story Summary from Tuleap.  Attempt to keep story summaries in the form taught in the lectures, i.e. the form "As a [persona], I [want to], [so that]".  Feel free to update your Tuleap issues into this form if they are not already.*
* *Give details of whether this story has been assigned to someone yet, and whether it is completed yet.*
* *Include a screenshots of any relevant attachments.*

Note: On TuLeap, there is no 'as a User' option, so we've substituted it with 'tester'.

**User Story 1**
URL Link to user-story: https://csee-tuleap.essex.ac.uk/plugins/tracker/?aid=6726
"As a user, I want to have a simple app where I can add my daily calorie intake in order to track my progress over time to help me reach my weight goals."
Acceptance Criteria: A dashboard that displays information on a user's daily calorie intake based on their inputs. 
This criteria is complete, and was assigned to Godwill Mandou.


**User Story 2**
URL Link to user-story: https://csee-tuleap.essex.ac.uk/plugins/tracker/?aid=9612
"As a user, I want to securely log in and manage my data in order to make sure that my progress is kept private."
Acceptance Criteria: Ensure a working log-in page for users, and make sure only users can see their statistics (no public information).
This criteria is complete, and was assigned to Olivia Hughes.


**User Story 3**
URL Link to user-story: https://csee-tuleap.essex.ac.uk/plugins/tracker/?aid=9621
"As a health-conscious user, I want to track my nutrients/nutritional breakdown (protein/carbs/fat) of my meals in order to balance my diet."
Acceptance Criteria: A dashboard or page with the user's daily nutritional breakdown of food they have consumed. This should total the amount of protein, carbs, fat, etc, they have consumed that day.
This criteria is complete, and was assigned to Kelvin Quaye.


**User Story 4**
URL Link to user-story: https://csee-tuleap.essex.ac.uk/plugins/tracker/?aid=9622
"As a user, I want to delete or edit food items in my food log, in order to correct mistakes or update my daily intake for more accurate readings."
Acceptance Criteria: A delete/edit button for food items that a user logs, which updates their statistics/the website accordingly. 
This criteria is complete, and was assigned to Oluwasetemi Daniel Bamidele.


*In addition to user stories (which is the main thing we are trying to teach for agile), try to include one or two other requirement modelling techniques, e.g. as listed in the lecture.*

**Use-Case Requirement 1**
Use-Case Title: "Registration"
Primary Actor: Website User
Story: The user should be able to successfully register an account on the website and enter information of all things that could influence their diet progress: such as height, weight, age, and gender. The website should take simple measurements to make registration uncomplicated and stress-free for the user. 

*Try to group the requirements under two sub-headings: functional requirements, and non-functional requirements.*

*When marking this section we will be looking to see your team has understood the correct way to represent User-Stories and one or more other requirement modelling methods, and the requirements listed are giving as much relevant information for the development team as possible.*

## Risk Assessment

*In this section list the risks you have identified for your project.  For each Risk identified:*

* *Include a URL link to the Tuleap risk issue.* 
* *Paste in the Risk's Description and Summary from Tuleap.  Also state the Impact and Likilihood.*
* *Give details of whether this story has been assigned to someone yet, and whether it is completed yet.*
* *Include, from the Tuleap description / comments, details of what mitigating actions are being taking and by whom.*

*When marking this section we will be looking to see several realistic risks have been noted, and are actively being tracked and mitigated against.*

**Risk 1: System downtime/outages**
URL Link to Risk: https://csee-tuleap.essex.ac.uk/plugins/tracker/?tracker=4382&aid=9630
Description: System downtime or outages means that the website becomes unavailable due to a server failure or bad deployment.
Likelihood: Unlikely
Impact: Moderate
Mitigation actions: monitoring the website and rolling updates regularly.
Mitigation actions taken by Olivia Hughes and Oluwasetemi Daniel Bamidele
No issues have been detected so far. 

**Risk 2: Security/privacy risks**
URL Link to Risk: 
Description: https://csee-tuleap.essex.ac.uk/plugins/tracker/?tracker=4382&aid=9634
Likelihood: Rare
Impact: Major
Mitigation actions: Password hashing, use HTTPS, secure coding, regular penetration testing on programmer's end. On a user's end, a mitigation would be to enforce strong password rules or session timeouts after multiple incorrect attempts.
Mitigation actions taken by Olivia Hughes & Kelvin Quaye
No issues have been detected so far. 

**Risk 3: Incorrect or incomplete data entry**
URL Link to Risk: https://csee-tuleap.essex.ac.uk/plugins/tracker/?tracker=4382&aid=9635
Description: User enters wrong nutrient/calorie values or incomplete entries
Likelihood: Liekly (human error by user)
Impact: Minor (can be changed)
Mitigation actions: Progress tracking would become inaccurate, but it would be human error at the fault of the user. To mitigate this, we need a delete/edit food feature. 
Mitigation actions taken by Godwill Mandou

**Risk 4: Low user engagement**
URL Link to Risk: https://csee-tuleap.essex.ac.uk/plugins/tracker/?tracker=4382&aid=9636
Description: Users would find the app too complex or boring to maintain logs, meaning that the website fails its goal.
Likelihood: Possible
Impact: Moderate
Mitigation actions: Simple UI & Progress charts
Mitigation actions taken by Godwill Mandou

**Risk 5: Accessibility issues**
URL Link to Risk: https://csee-tuleap.essex.ac.uk/plugins/tracker/?tracker=4382&aid=9640
Description: Users with sight impairments cannot effectively use the website
Likelihood: Possible
Impact: Minor
Mitigation actions: High-contrast colours, screen-reader reports
Mitigation actions taken by Godwill Mandou