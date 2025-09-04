># Interview Questions
>
>> How can you connect database with spring application?
>
>> What is H2 database? 
>
>> What is JPQL & HQL?
>
>>What is JP Queries?
>
>>SQL Injection?
> 
>>Reverse SQL Injection?
> 
>>What is fallback point?
> -> configure the fallback method using circuit braker design pattern.

> # Note: 
>> Save method generate the primary key

for next session: Web client Feign client


># Assignment - 1:
>- application A: product(e-commerce) CRUD operation: 9091
>- application B: order: CRUD consume product application, use its GetById api - persist into app B's database: 9092 (rest template code)


># Assignment - 2:
>- App A: get api, which can fetch git user data from github
>- App B: Git user CRUD: post call to insert new git user with username:
> - - user that username: and consume App A api which will give you all git user
> - - Persist that to db
> - - Return it back
> - - rest of operation should be with your own db
>- Spe operation: for get API with username: first check in database: 
>- - if you have record fir that username: 
>- - fetch it from db and give response back
>- - if you have not record in db: then consume App A: fetch data: persist data and then send response back