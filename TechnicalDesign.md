# Technical Design 

Using in memory job queue

## Database Tables
- Pokemons
- Job Queue
- Logs

### Table Columns
Pokemons table

- Pokemon Id 
- Name (PK) String

Logs table

- Log id (PK) 
- Job id
- Timestamp TIMESTAMP
- action String
- result (success or fail) String


## Queue Jobs

All the worker needs is the  query and the name of the function to call 
to be able to process a job

## Components

#### Controller Folder
- PokemonController

receive http requests and return http response 

#### Service Folder
- PokemonService
process the PokemonController queries this will call the pokemon api endpoints
coordinate submitting imports and retrieving saved pokemon

#### Job Folder

-ImportJob
Hold a job ID and Pokemon Name

#### Worker folder

- WorkerQueue hold pending ImportJob objects
- PokemonWorker 
Takes jobs, call pokeAPI through the service code, and save results through the repository

#### Model folder

-PokemonModel (int id, string name)
represent pokemon data in java

#### Repository Folder
Im not sure what goes in here either ive never done it before
- PokemonRepository Execute SQL through JDBC to save and read pokemon

