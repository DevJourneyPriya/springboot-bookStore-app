package com.myproject.bookStore.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myproject.bookStore.Model.Book;
import com.myproject.bookStore.Model.MyBookList;
import com.myproject.bookStore.Repository.BookRepository;
import com.myproject.bookStore.Repository.MyBookListRepository;
import com.myproject.bookStore.Services.BookService;
import com.myproject.bookStore.Services.MyBookListService;

@Controller
public class BookController {
	
	
	@Autowired
	private MyBookListRepository myBookListRepo;
	
	@Autowired
	private MyBookListService myBookListService;
	
	private final BookRepository bookRepository;
	
	public BookController(BookRepository bookRepository)
	{
		this.bookRepository=bookRepository;
	}
	
	@Autowired
	private BookService bookService;
	
	
	@GetMapping("/book_register")
	public String showBookRegister(Model model) {
		model.addAttribute("book", new Book());
		model.addAttribute("bookList", bookService.getAllBooks());
		return "book_register";
	}

	
	@PostMapping("/book_register")
	public String saveBook(@ModelAttribute Book book) {
		bookService.save(book);
		return "redirect:/avilable_book";
	}


	
	
	// ---------------- ADD TO MY BOOK ----------------
		@GetMapping("/add-to-mybook/{id}")
		public String addToMyBook(@PathVariable Long id) {

			Book book = bookService.getBookById(id);

			if (book != null) {
				MyBookList myBook = new MyBookList();
				myBook.setName(book.getName());
				myBook.setAuthor(book.getAuthor());
				myBook.setPrice(book.getPrice());

				myBookListService.saveMyBookList(myBook);
			}

			return "redirect:/my_book";
		}
	
	//My_Book
		
		@GetMapping("/my_book")
		public String showMyBook(Model model) {
			List<MyBookList> list = myBookListService.getAllMyBookLists();
			//model.addAttribute("myBookList", myBookListService.getAllMyBookLists());
			model.addAttribute("bookList", list);
			return "my_book";
		}
	
	
	//Avilable book
	
	@GetMapping("/avilable_book")
	public String showAvailableBooks(Model model) {
		List<Book> list = bookService.getAllBooks();
		model.addAttribute("bookList", list);
		return "avilable_book";
	}

	
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book book)
	{
		bookService.save(book);
		return "redirect =:/avilable_book";
	}
	
	//Delete book
	
	@GetMapping("/deleteMyBook/{id}")
	public String deleteBook(@PathVariable Long id)
	{
		myBookListService.deleteById(id);
		return "redirect:/my_book";
	}
	
	//Edit- Open form
	
	
	@GetMapping("/editMyBook/{id}")
	public String updateBook(@PathVariable Long id,Model model)
	{
		MyBookList b = myBookListService.getBookById(id);
		model.addAttribute("b",b);
		return "editMyBook";
		
	}
	
	//save -update data
	
	@PostMapping("/updateMyBook")
	public String updateMyBook(@ModelAttribute("b") MyBookList b)
	{
		myBookListService.save(b);
		return "redirect:/my_book";
	}
	
	//delete-book
	
	@GetMapping("/DeleteBook/{id}")
	public String DeleteBook(@PathVariable Long id)
	{
		bookService.deleteById(id);
		return "redirect:/avilable_book";
	}
}
