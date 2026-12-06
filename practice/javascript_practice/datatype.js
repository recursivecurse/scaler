let num = 10;
let infinity = -Infinity;
console.log(0/0);

let currentSession = null;

const id1 = Symbol("id");
console.log(id1)

let bigNum = 100000000001n;

console.log(typeof bigNum)


function sum(a,b)
{
    return a+b;
}

console.log(sum(5,20));

var sum2 = (a,b)=>{
    return a+b;
}

console.log(sum(10,3))


const user = {

    name: "Aditya",
    number: 23423423,
    getName: function (){
        return this.name;
    }
}

console.log(user.getName())

const users = []
