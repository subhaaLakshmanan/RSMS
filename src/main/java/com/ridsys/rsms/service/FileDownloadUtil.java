package com.ridsys.rsms.service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

public class FileDownloadUtil {
private Path foundfile;
public Resource getFileasResource(String filecode)throws IOException,URISyntaxException
{
	String paths="/var/www/html/ts/";
//	System.out.println("filecode:"+filecode);
	Path directorypath=Paths.get(paths);

	System.out.println("directorypath:"+directorypath);
	Files.list(directorypath).forEach(file -> {
		System.out.println("file:"+file);
		if(file.getFileName().toString().startsWith(filecode))
		{
			System.out.println("testfile");
			foundfile=file;
			return;
		}
	});
	if(foundfile!=null)
	{
		return new UrlResource(foundfile.toUri());
	}
	return null;
}
}
