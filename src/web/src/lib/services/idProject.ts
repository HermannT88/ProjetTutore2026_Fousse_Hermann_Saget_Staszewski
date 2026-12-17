export class idProject{

    static generateId(): number{
        return Math.floor((Math.random() * 100) + 1);
    }
}