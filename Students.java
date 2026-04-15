

public class Students  
{

    private int id;
    private String name;
    private String mob;
    private int age;
    private float marks;

    
    public Students() 
	{
		super();
	
	}


	public Students(int id, String name, String mob, int age, float marks) 
	{
		super();
		this.id = id;
		this.name = name;
		this.mob = mob;
		this.age = age;
		this.marks = marks;
	}


	public int getId() 
	{
		return id;
	}


	public void setId(int id) 
	{
		this.id = id;
	}


	public String getName() 
	{
		return name;
	}


	public void setName(String name) 
	{
		this.name = name;
	}


	public String getMob() 
	{
		return mob;
	}


	public void setMob(String mob) 
	{
		this.mob = mob;
	}


	public int getAge() 
	{
		return age;
	}


	public void setAge(int age) 
	{
		this.age = age;
	}


	public float getMarks() 
	{
		return marks;
	}


	public void setMarks(float marks) 
	{
		this.marks = marks;
	}


	@Override
	public String toString() 
	{
		return "Student [id=" + id + ", name=" + name + ", mob=" + mob + ", age=" + age + ", marks=" + marks + "]";
	}

    
}
