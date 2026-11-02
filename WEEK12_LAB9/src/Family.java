
public class Family {
    // Constant(s)
    private static final int MAX_SIZE = 10;

    // Data members
    private Person[] people;
    private int numberOfPeople;

    public Family() {
        this.people = new Person[MAX_SIZE];
        this.numberOfPeople = 0;
    }

    public void display() {
        int index;

        for (index=0; index < numberOfPeople; index++) {
            System.out.println(people[index]);
        }
    }

    public boolean addPerson(String name, int age) {
        if (numberOfPeople >= MAX_SIZE - 1)
        {
            return false;
        }

        people[numberOfPeople] = new Person(name, age);
        numberOfPeople++;

        return true;
    }

    public void birthday(String name) {
        int index = 0;

        for (index=0; index < numberOfPeople; index++) {
            if (people[index].getName().equalsIgnoreCase(name)) {
                people[index].incrementAge();

                break;
            } // end of if
        } // end of for loop
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public int getTotalAge() {
        int totalAge = 0;
        int index;

        for (index=0; index < numberOfPeople; index++) {
            totalAge = totalAge + people[index].getAge();
        }

        return totalAge;
    }


}
