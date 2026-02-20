package com.ms.msclientes.application.port.input;

import com.ms.msclientes.application.ApplicationException;
import com.ms.msclientes.infrastructurecross.application.ErrorResponse;
import com.ms.msclientes.domain.DomainException;
import com.ms.msclientes.infrastructure.persistence.repository.RepositoryCacheException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface IErrorHandlerController {
    ResponseEntity<ErrorResponse> domainException(HttpServletRequest request, DomainException e);

    ResponseEntity<ErrorResponse> applicationException(HttpServletRequest request, ApplicationException e);

    ResponseEntity<ErrorResponse> reposotoryException(HttpServletRequest request, RepositoryCacheException e);
}
