package vnpt.tech.config;

import org.apache.poi.util.IOUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vnpt.tech.exceptions.BadRequestAlertException;
import vnpt.tech.utils.FileUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;

@RestController
@RequestMapping("/auth/api")
public class FileEndpoint {

    @GetMapping(path = "/download")
    public void download(HttpServletResponse response, @RequestParam("filePath") String filePath) throws IOException {
        validateFileName(filePath);
        InputStream input = new FileInputStream(filePath);
        File file = new File(filePath);

        String name = "attachment;filename=" + file.getName();
        response.addHeader("Content-disposition", name);
        response.setContentType(FileUtils.getContentType(file.getName()));
        IOUtils.copy(input, response.getOutputStream());
        response.flushBuffer();
    }

    @GetMapping(path = "/template")
    public void getTemplate(HttpServletResponse response, @RequestParam("fileName") String fileName) throws IOException{
        ClassLoader classLoader = getClass().getClassLoader();
        InputStream template = classLoader.getResourceAsStream("template/" + fileName);
        String name = "attachment;filename=" + fileName;
        response.addHeader("Content-disposition", name);
        response.setContentType(FileUtils.getContentType(fileName));
        IOUtils.copy(template, response.getOutputStream());
        response.flushBuffer();
    }

    @GetMapping(path = "/sample")
    public void getSample(HttpServletResponse response, @RequestParam("filePath") String filePath) throws IOException {
        ClassLoader classLoader = getClass().getClassLoader();
        InputStream template = classLoader.getResourceAsStream("template/" + filePath);

        String baseFileName = Paths.get(filePath).getFileName().toString();
        String name = "attachment;filename=" + baseFileName;
        response.addHeader("Content-disposition", name);
        response.setContentType(FileUtils.getContentType(baseFileName));
        IOUtils.copy(template, response.getOutputStream());
        response.flushBuffer();
    }


    public void validateFileName(String fileName){
        if(fileName.contains("../") || fileName.contains("..\\")){
            throw new BadRequestAlertException("", "Invalid path", "InvalidPath");
        }

        if(fileName.matches("%2e%2e%2f|%2e%2e/|..%2f|%2e%2e%5c|%2e%2e\\|..%5c|%252e%252e%255c|..%255c|..%255c|..%c1%9c|%00")){
            throw new BadRequestAlertException("", "Invalid path", "InvalidPath");
        }

        int pos = fileName.lastIndexOf('.');
        String extension = fileName.substring(pos+1);
        if(!extension.toLowerCase().matches("zip|rar|jpg|jpeg|png|bmp|xlsx|doc|xls|pdf|docx|txt")) {
            throw new BadRequestAlertException("", "Invalid path", "InvalidPath");
        }
    }
}
