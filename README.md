# Word Count Tool

A comprehensive Java application for counting words in text content with backend database connectivity.

## Features

- **User-friendly GUI**: Intuitive interface for content input and processing
- **File Processing**: Load and process text files of various formats
- **Content Formatting**: Format text in uppercase, lowercase, or title case
- **Database Storage**: Backend connectivity with H2 database for storing processed content
- **Processing History**: View history of all processed content with statistics
- **Word Count Calculation**: Accurate word counting using String class methods

## Architecture

### Backend Components
- **Entity**: `ContentEntity` - Data model for content storage
- **DAO**: `ContentDAO` - Database access operations
- **Repository**: `ContentRepository` - Data access abstraction layer
- **Controller**: `WordCountController` - Business logic coordination
- **Service**: `WordCountService` - Core word counting and file operations

### Frontend
- **GUI**: Swing-based user interface with multiple panels for different functionalities

## How to Run

1. Compile the project:
   ```bash
   mvn compile
   ```

2. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.wordcount.WordCountApplication"
   ```

## Usage

1. **Manual Input**: Type or paste content directly into the text area
2. **File Loading**: Use "Load File" to process existing text files
3. **Word Counting**: Click "Count Words" to process content and save to database
4. **Content Formatting**: Select format type and apply formatting
5. **History**: View processing history in the right panel

## Technical Details

- **Database**: H2 in-memory database for session storage
- **File Storage**: Processed content saved to `processed_content/` directory
- **Supported Formats**: .txt, .java, .py, .js, .html, .css files
- **Word Counting**: Uses String.split() with regex for accurate counting