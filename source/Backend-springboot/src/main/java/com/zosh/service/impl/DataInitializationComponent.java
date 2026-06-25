package com.zosh.service.impl;

import com.zosh.domain.UserRole;
import com.zosh.modal.User;
import com.zosh.modal.Genre;
import com.zosh.modal.SubscriptionPlan;
import com.zosh.modal.Book;
import com.zosh.repository.UserRepository;
import com.zosh.repository.GenreRepository;
import com.zosh.repository.SubscriptionPlanRepository;
import com.zosh.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DataInitializationComponent implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final GenreRepository genreRepository;
    private final SubscriptionPlanRepository subscriptionPlanRepository;
    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        initializeAdminUser();
        initializeGenres();
        initializeSubscriptionPlans();
        initializeBooks();
    }

    private void initializeAdminUser() {
        String adminUsername = "codewithzosh@gmail.com";

        if (userRepository.findByEmail(adminUsername)==null) {
            User adminUser = new User();

            adminUser.setPassword(passwordEncoder.encode("codewithzosh"));
            adminUser.setFullName("zosh");
            adminUser.setEmail(adminUsername);
            adminUser.setRole(UserRole.ROLE_ADMIN);

            User admin=userRepository.save(adminUser);
        }
    }

    private void initializeGenres() {
        if (genreRepository.count() == 0) {
            String[][] genresData = {
                {"FICTION", "Fiction", "Literary works that tell stories which are imaginary", "1"},
                {"NON_FICTION", "Non-Fiction", "Literary works based on facts and real events", "2"},
                {"SCIENCE_FICTION", "Science Fiction", "Fiction based on imagined future scientific or technological advances", "3"},
                {"FANTASY", "Fantasy", "Fiction involving magic and adventure", "4"},
                {"MYSTERY", "Mystery", "Fiction dealing with the solution of a crime or the unraveling of secrets", "5"},
                {"THRILLER", "Thriller", "Fiction characterized by fast pacing, frequent action, and resourceful heroes", "6"},
                {"ROMANCE", "Romance", "Fiction focused on romantic relationships", "7"},
                {"HORROR", "Horror", "Fiction intended to frighten, scare, or disgust", "8"},
                {"BIOGRAPHY", "Biography", "Account of someone's life written by someone else", "9"},
                {"AUTOBIOGRAPHY", "Autobiography", "Account of a person's life written by that person", "10"},
                {"HISTORY", "History", "Books about past events and historical periods", "11"},
                {"SCIENCE", "Science", "Books about natural sciences and scientific discoveries", "12"},
                {"TECHNOLOGY", "Technology", "Books about technological developments and applications", "13"},
                {"SELF_HELP", "Self Help", "Books designed to help readers solve personal problems", "14"},
                {"BUSINESS", "Business", "Books about business, economics, and management", "15"},
                {"EDUCATION", "Education", "Books about learning, teaching, and educational topics", "16"},
                {"CHILDREN", "Children", "Books specifically written for children", "17"},
                {"YOUNG_ADULT", "Young Adult", "Books written for readers aged 12-18", "18"},
                {"POETRY", "Poetry", "Literary work in verse form", "19"},
                {"DRAMA", "Drama", "Literary works intended for theatrical performance", "20"},
                {"TRAVEL", "Travel", "Books about travel experiences and destinations", "21"},
                {"COOKING", "Cooking", "Books about food preparation and recipes", "22"},
                {"ART", "Art", "Books about visual arts, music, and artistic expression", "23"},
                {"RELIGION", "Religion", "Books about religious beliefs, practices, and texts", "24"},
                {"PHILOSOPHY", "Philosophy", "Books about fundamental questions regarding existence, knowledge, and ethics", "25"},
                {"OTHER", "Other", "Books that don't fit into other categories", "26"}
            };

            for (String[] data : genresData) {
                Genre genre = new Genre();
                genre.setCode(data[0]);
                genre.setName(data[1]);
                genre.setDescription(data[2]);
                genre.setDisplayOrder(Integer.parseInt(data[3]));
                genre.setActive(true);
                genre.setParentGenre(null);
                genreRepository.save(genre);
            }
        }
    }

    private void initializeSubscriptionPlans() {
        if (subscriptionPlanRepository.count() == 0) {
            // Monthly Plan
            SubscriptionPlan monthly = new SubscriptionPlan();
            monthly.setPlanCode("MONTHLY");
            monthly.setName("Monthly Plan");
            monthly.setDescription("Access to library for 1 month");
            monthly.setDurationDays(30);
            monthly.setPrice(29900L);
            monthly.setCurrency("INR");
            monthly.setMaxBooksAllowed(5);
            monthly.setMaxDaysPerBook(14);
            monthly.setDisplayOrder(1);
            monthly.setIsActive(true);
            monthly.setIsFeatured(false);
            monthly.setBadgeText(null);
            monthly.setCreatedBy("system");
            subscriptionPlanRepository.save(monthly);

            // Quarterly Plan
            SubscriptionPlan quarterly = new SubscriptionPlan();
            quarterly.setPlanCode("QUARTERLY");
            quarterly.setName("Quarterly Plan");
            quarterly.setDescription("Access to library for 3 months with extended benefits");
            quarterly.setDurationDays(90);
            quarterly.setPrice(79900L);
            quarterly.setCurrency("INR");
            quarterly.setMaxBooksAllowed(10);
            quarterly.setMaxDaysPerBook(21);
            quarterly.setDisplayOrder(2);
            quarterly.setIsActive(true);
            quarterly.setIsFeatured(true);
            quarterly.setBadgeText("Best Value");
            quarterly.setCreatedBy("system");
            subscriptionPlanRepository.save(quarterly);

            // Yearly Plan
            SubscriptionPlan yearly = new SubscriptionPlan();
            yearly.setPlanCode("YEARLY");
            yearly.setName("Yearly Plan");
            yearly.setDescription("Best value - Full year access with maximum benefits");
            yearly.setDurationDays(365);
            yearly.setPrice(249900L);
            yearly.setCurrency("INR");
            yearly.setMaxBooksAllowed(15);
            yearly.setMaxDaysPerBook(30);
            yearly.setDisplayOrder(3);
            yearly.setIsActive(true);
            yearly.setIsFeatured(true);
            yearly.setBadgeText("Most Popular");
            yearly.setCreatedBy("system");
            subscriptionPlanRepository.save(yearly);
        }
    }

    private void initializeBooks() {
        if (bookRepository.count() == 0) {
            // 1. Technology / Computer Science Books
            createBook("978-0-13-468599-1", "Effective Java", "Joshua Bloch", "TECHNOLOGY", "Addison-Wesley", LocalDate.of(2017, 12, 18), "English", 412, "The definitive guide to Java platform best practices, updated for Java 9.", 10, 10, new BigDecimal("899.00"), "https://images-na.ssl-images-amazon.com/images/I/417z482-1AL._SX379_BO1,204,203,200_.jpg");
            createBook("978-0-13-235088-4", "Clean Code", "Robert C. Martin", "TECHNOLOGY", "Prentice Hall", LocalDate.of(2008, 8, 11), "English", 464, "A Handbook of Agile Software Craftsmanship.", 8, 8, new BigDecimal("999.00"), "https://images-na.ssl-images-amazon.com/images/I/41xSh4ndyQL._SX376_BO1,204,203,200_.jpg");
            createBook("978-0-13-449416-6", "Clean Architecture", "Robert C. Martin", "TECHNOLOGY", "Prentice Hall", LocalDate.of(2017, 9, 10), "English", 432, "A Craftsman's Guide to Software Structure and Design.", 7, 7, new BigDecimal("1099.00"), "https://images-na.ssl-images-amazon.com/images/I/41-sN-m-tKL._SX376_BO1,204,203,200_.jpg");

            // 2. Science Fiction
            createBook("978-0-451-52493-5", "1984", "George Orwell", "SCIENCE_FICTION", "Signet Classic", LocalDate.of(1950, 7, 1), "English", 328, "A dystopian social science fiction novel and cautionary tale.", 15, 15, new BigDecimal("299.00"), "https://images-na.ssl-images-amazon.com/images/I/71kxa1-gGUR.jpg");
            createBook("978-0-06-085052-4", "Brave New World", "Aldous Huxley", "SCIENCE_FICTION", "Harper Perennial", LocalDate.of(1998, 9, 1), "English", 288, "A dystopian novel set in a futuristic World State, inhabited by genetically modified citizens.", 12, 12, new BigDecimal("350.00"), "https://images-na.ssl-images-amazon.com/images/I/81zE42g7waL.jpg");

            // 3. Fantasy
            createBook("978-0-618-64015-7", "The Lord of the Rings", "J.R.R. Tolkien", "FANTASY", "Houghton Mifflin", LocalDate.of(2005, 10, 12), "English", 1216, "One Ring to rule them all, One Ring to find them, One Ring to bring them all and in the darkness bind them.", 5, 5, new BigDecimal("1499.00"), "https://images-na.ssl-images-amazon.com/images/I/51w+3hG2uFL.jpg");
            createBook("978-0-7475-3269-9", "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "FANTASY", "Bloomsbury", LocalDate.of(1997, 6, 26), "English", 223, "The first novel in the Harry Potter series, introducing the wizarding world.", 20, 20, new BigDecimal("499.00"), "https://images-na.ssl-images-amazon.com/images/I/81YOuOGFCjL.jpg");

            // 4. Fiction / Classics
            createBook("978-0-451-52838-4", "The Great Gatsby", "F. Scott Fitzgerald", "FICTION", "Scribner", LocalDate.of(2004, 9, 30), "English", 180, "A story of the high-flying life in Long Island in the 1920s.", 10, 10, new BigDecimal("250.00"), "https://images-na.ssl-images-amazon.com/images/I/71FTb9X6qPL.jpg");
            createBook("978-0-446-31078-9", "To Kill a Mockingbird", "Harper Lee", "FICTION", "Grand Central Publishing", LocalDate.of(1988, 10, 11), "English", 384, "The Pulitzer Prize-winning masterpiece of honor and injustice in the deep South.", 14, 14, new BigDecimal("399.00"), "https://images-na.ssl-images-amazon.com/images/I/81gepf1eMqL.jpg");

            // 5. Business / Self Help
            createBook("978-0-7432-7075-5", "The 7 Habits of Highly Effective People", "Stephen R. Covey", "SELF_HELP", "Free Press", LocalDate.of(2004, 11, 9), "English", 381, "A business and self-help book that focuses on developing effective habits.", 10, 10, new BigDecimal("499.00"), "https://images-na.ssl-images-amazon.com/images/I/81d5UpWElgL.jpg");
            createBook("978-1-5011-1110-5", "Principles: Life and Work", "Ray Dalio", "BUSINESS", "Simon & Schuster", LocalDate.of(2017, 9, 19), "English", 592, "Legendary investor Ray Dalio shares the unconventional principles he's developed.", 8, 8, new BigDecimal("799.00"), "https://images-na.ssl-images-amazon.com/images/I/6182B-eWvEL.jpg");
            createBook("978-0-8129-8160-5", "The Power of Habit", "Charles Duhigg", "SELF_HELP", "Random House", LocalDate.of(2014, 1, 7), "English", 416, "Why we do what we do in life and business.", 11, 11, new BigDecimal("399.00"), "https://images-na.ssl-images-amazon.com/images/I/71YF93b6e8L.jpg");

            // 6. Science / History
            createBook("978-0-06-231609-7", "Sapiens: A Brief History of Humankind", "Yuval Noah Harari", "HISTORY", "Harper", LocalDate.of(2015, 2, 10), "English", 512, "Sapiens tackles some of the biggest questions of history and of the modern world.", 15, 15, new BigDecimal("599.00"), "https://images-na.ssl-images-amazon.com/images/I/713jIoMO3UL.jpg");
            createBook("978-0-307-27767-1", "A Brief History of Time", "Stephen Hawking", "SCIENCE", "Bantam Books", LocalDate.of(1998, 9, 1), "English", 212, "Hawking's landmark book about the origins and evolution of the universe.", 9, 9, new BigDecimal("450.00"), "https://images-na.ssl-images-amazon.com/images/I/51+nU1-P3FL.jpg");
        }
    }

    private void createBook(String isbn, String title, String author, String genreCode, String publisher, LocalDate publicationDate, String language, Integer pages, String description, Integer totalCopies, Integer availableCopies, BigDecimal price, String coverImageUrl) {
        Optional<Genre> genreOpt = genreRepository.findByCode(genreCode);
        if (genreOpt.isPresent()) {
            Book book = new Book();
            book.setIsbn(isbn);
            book.setTitle(title);
            book.setAuthor(author);
            book.setGenre(genreOpt.get());
            book.setPublisher(publisher);
            book.setPublicationDate(publicationDate);
            book.setLanguage(language);
            book.setPages(pages);
            book.setDescription(description);
            book.setTotalCopies(totalCopies);
            book.setAvailableCopies(availableCopies);
            book.setPrice(price);
            book.setCoverImageUrl(coverImageUrl);
            book.setActive(true);
            bookRepository.save(book);
        }
    }
}
