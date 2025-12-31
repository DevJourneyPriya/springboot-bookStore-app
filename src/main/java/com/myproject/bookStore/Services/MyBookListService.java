package com.myproject.bookStore.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.myproject.bookStore.Model.MyBookList;
import com.myproject.bookStore.Repository.MyBookListRepository;

@Service
public class MyBookListService{

	@Autowired
	private MyBookListRepository mybookListRepo;
	
	public List<MyBookList> getAllMyBookLists()
	{
		return mybookListRepo.findAll();
	}
	
	/*public void saveMyBookList(MyBookList myBookList)
	{
		mybookListRepo.save(myBookList);
	}*/

	public void save(MyBookList book)
	{
		mybookListRepo.save(book);
	}
	
	
	public void deleteById(Long id)
	{
		mybookListRepo.deleteById(id);
	}
	
	public MyBookList getBookById(Long id)
	{
		return mybookListRepo.findById(id).orElse(null);
	}

	public void saveMyBookList(MyBookList myBook) {
		// TODO Auto-generated method stub
		
		mybookListRepo.save(myBook);
	}
	

	

	
}
