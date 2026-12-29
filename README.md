| Item | What to define |
|---|---|
| **Scope and requirements** | What the first version does, its inputs and outputs, and what you’re leaving out |
| **Acceptance criteria** | Observable conditions that prove each feature works |
| **API contracts** | Endpoint paths, request bodies, responses, and status codes |
| **Data and job lifecycle** | What you store and how a job changes state |
| **Failure behavior** | What the client sees and how the app recovers when something fails |
| **Implementation milestones** | Small pieces you can build and verify individually |

# Scope and requirements 
- The first version accepts a name of a pokemon. 
makes an api request and store the returned value into a database
- im leaving out nothing this is to just practice making api calls. Adding the request to a queue
having a worker call the api and then a worker put it in a database

# Acceptance criteria 
- For the gateway to work all I need is a response that the worker received it so 202 response
- For the api call to work i need to get a 200 showing the pokemon is valid
- for the data to appear in the database after getting the api response

# API Contracts
- /pokemon/{name}  

request body just takes in a name at the api endpoint. the response will be a json object
and status code will be 404 for could not connect to worker and 202 for worker connected. 

# Data and job lifecycle 
- I store data about a pokemon just the name and element type.
- A worker updates the status of the job. When a user makes a request it gets put into a queue with a job id
and a status unclaimed. Then once a worker gets the job what happens next is the status changes to running. 
The next status change happens once the data has successfully been commited to the database and then the worker will log it as completed
if it fails at any point in time it will be logged as a failed status and retried later on.

# Failure Behavior
- The client gets an error message but there will be no recovery for when something fails for now

# Implementation milestones 
- Create api gateway
- create queue
- create worker
- complete api request
- store in database