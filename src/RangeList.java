
public class RangeList extends IntegerList{
	public RangeList() {
		super();
	}
	public RangeList(int lowerBound, int upperBound) {
		super();
		//TODO if lower > Upper throw illigealArgExc
			if (lowerBound > upperBound){
				throw new IllegalArgumentException("The upper "
						+ "bound must be greater than or equal to the lower bound.");
			}
		for (int i = lowerBound; i <= upperBound; i++) {
			super.insert(size(), i);
		}
	}

	public void add(int lowerBound, int upperBound) {
		//TODO lower>upper -> IllegalArgExc same message
		if (lowerBound > upperBound){
			throw new IllegalArgumentException("The upper bound must be greater than or equal to the lower bound.");
		}
		//TODO integer list is empty, add the whole range
		if (size() == 0) {
			for(int i = lowerBound; i <= upperBound; i++) {  
				super.insert(size(), i);
			}
			return;
		}
		
		int currentLowerVal = get(0);
		int currentUpperVal = get(size() - 1);
		
		//TODO if lower < current first element, extended left <--
		if (lowerBound < currentLowerVal) {
			int position = 0;
			for(int i = lowerBound; i < currentLowerVal; i++) {
				super.insert(position, i);
				position++;
			}
		}
		//TODO if upper > current last element, extend to --> right
		if (upperBound > currentUpperVal) {
			for(int i = currentUpperVal + 1; i <= upperBound; i++) {
				super.insert(size(), i);
			}
		}
		
	}
	public void remove(int lowerBound, int upperBound) {
		//TODO lower>upper -> IllegalArgExc same message
		if (lowerBound > upperBound){
			throw new IllegalArgumentException("The upper "
					+ "bound must be greater than or equal to the lower bound.");
		}
		//TODO empty list -> UnsupportedOperationExc
		if(size() == 0) {
			throw new UnsupportedOperationException("Cannot remove range from an empty list.");
		}
		 
		int currentLowerVal =get(0);
		int currentUpperVal = get(size() -1);
				
		//TODO range outside the list - > IllegalArgExc
		if (lowerBound < currentLowerVal || upperBound > currentUpperVal){
			throw new IllegalArgumentException("Lower and/or upper bounds are out of the current list range.");
		} 
		//TODO range not touching the first or last element -> IllegalArgExc
		//"Cannot remove non-terminal ranges"
		if (lowerBound != currentLowerVal && upperBound != currentUpperVal)
		//TODO otherwise, use remove(integer) to remove range.
			throw new IllegalArgumentException("Cannot remove non-terminal ranges");
		
	int count = upperBound - lowerBound + 1;
	if (lowerBound == currentLowerVal) {
		for(int i = 0; i < count; i++) {
			remove(0);
		}
	} else {
		for(int i = 0; i < count; i++) {
			remove(size() - 1);
			}
		}
		
	
	}
	
	
	@Override
	public void insert(int index, int integer) {
		//TODO throw UnsuppportedException
		throw new UnsupportedOperationException();
	}
	
	@Override
	public void add(int integer) {
		//TODO throw unsuportedOpExc
		throw new UnsupportedOperationException();
	}
}
