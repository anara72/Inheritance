
    public class Dancer extends Person {
        private String groupName;
        private String dancing;

        public Dancer(String name, String designation, String groupName, String dancing) {
            super(name, designation);
            this.groupName = groupName;
            this.dancing = dancing;
        }

        public void printDancerInfo() {
            super.printinfo();
            System.out.println("GroupName :" + groupName);
            System.out.println("Dancing :" + dancing);

        }

        public String getGroupName() {

            return groupName;
        }

        public String getDancing() {
            return dancing;
        }


        public void learn() {
            System.out.println("dancer is learning");
        }



        public void walk() {
            System.out.println("dancer is walking");
        }

        @Override
        public void eat() {
            System.out.println("dancer is eating");
        }

        public void dancing() {
            System.out.println("dancer is dancing");
        }

        @Override
        public String toString() {
            return "Dancer{" +
                    "groupName='" + groupName + '\'' +
                    '}';
        }
    }


