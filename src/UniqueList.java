
public class UniqueList extends IntegerList {
	
	public UniqueList() {
		super();
	}
	
public UniqueList(int capacity) {
	super(capacity);
	}

	@Override
	public void add(int integer) {
		//TODO if integer is already on the list, throw illegalArgException
		if (indexOf(integer) != -1) { //indexOf does the job
			throw new IllegalArgumentException("The integer " + integer + " is already in the list.");
			//TODO otherwise, call super.add(integer)
		} super.add(integer);		
	}
	
	@Override
	public void insert(int index, int integer) {
		//TODO same duplicate check as add
		if (indexOf(integer) != -1) {
			throw new IllegalArgumentException("The integer " + integer + " is already in the list.");
		}
		//TODO otherwise call super.insert(index, integer
	super.insert(index, integer);
	}
}

