public class SimpleUser {
    public class SimpleUser implements User{
        Chat chat;
        String name;

        public SimpleUser(String name, Chat chat){
            this.name = name;
            this.chat = chat;
        }

        public String getName(){
            return name;
        }
        public void setMessage(String message){}
    }
}

