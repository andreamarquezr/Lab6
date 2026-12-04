
public class SortedList extends IntegerList {
	
	public SortedList() {
		super();
	}
	
	public SortedList(int capacity) {
		super(capacity);
		}

	@Override
	public void add(int integer) {
		//TODO if the position where int belongs  to keep ascending order
		int position = size();
		for(int i = 0 ; i < size(); i++) {
			if (get(i) >= integer) {
				position = i;
				break;
			}
		}
		//TODO call all super.inster(position, integer)
		super.insert(position, integer);
	}
	
	@Override
	public void insert(int index, int integer) {
		//TODO throw UnsupportedOperationException
		throw new UnsupportedOperationException("The capacity cannot be "
				+ "less than" + integer);
	}
}
