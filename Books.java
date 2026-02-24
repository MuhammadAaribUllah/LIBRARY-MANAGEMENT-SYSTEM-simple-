public class Books {
    private int id;
    public String name;
    public String author;
    public String category;

    public Books(int id,String name,String author,String category){
        if(name== null|| name.trim().isEmpty()){
            System.out.println("PLease Enter a valid name");
        }
        if(author== null || author.trim().isEmpty()){
            System.out.println("please enter the book's author name");
        }
        if(category!="fiction" || category!="nonfiction"){
            System.out.println("Please select a valid category i.e fiction or nonfiction");
        }
        this.id=id;
        this.name=name;
        this.author=author;
        this.category=category;
    }
        public Books(String name, String author, String category) {
        this.name = name;
        this.author=author;
        this.category=category;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name; 
    }
    public String getauthor() {
        return author; 
    }
    public String getcategory() { 
        return category; 
    }

    // Setters (except id because  its auto-generated)
    public void setName(String name) { 
        this.name = name; 
    }
    public void setauthor(String author) { 
        this.author = author; 
    }
    public void setcategory(String category) { 
        this.category = category; 
    }
    @Override //over ride because the object already has another toString function that return a hash code 
    public String toString() {
        return "Books [ID=" + id + ", Name=" + name + ", author=" + author + ", category=" + category + "]";
    }
}

