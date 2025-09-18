package com.alipay.sofa.demo.server;

import org.springframework.boot.autoconfigure.web.ErrorProperties;
import org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorViewResolver;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.http.MediaType;

import java.util.List;

/**
 * @author xueliu
 * @version SofaBasicErrorController.java, v 0.1 2024/8/27 17:22 xueliu Exp $
 */
//public class SofaBasicErrorController extends BasicErrorController {

//    public SofaBasicErrorController(ErrorAttributes errorAttributes, ErrorProperties errorProperties) {
//        super(errorAttributes, errorProperties);
//    }
//
//    public SofaBasicErrorController(ErrorAttributes errorAttributes, ErrorProperties errorProperties, List<ErrorViewResolver> errorViewResolvers) {
//        super(errorAttributes, errorProperties, errorViewResolvers);
////    }
//
//    @Override
//    protected ErrorAttributeOptions getErrorAttributeOptions(HttpServletRequest request, MediaType mediaType) {
//        Object attribute = request.getAttribute("javax.servlet.error.exception");
//        if (attribute )
//        ErrorAttributeOptions options = ErrorAttributeOptions.defaults();
//        if (this.errorProperties.isIncludeException()) {
//            options = options.including(ErrorAttributeOptions.Include.EXCEPTION);
//        }
//        if (isIncludeStackTrace(request, mediaType)) {
//            options = options.including(ErrorAttributeOptions.Include.STACK_TRACE);
//        }
//        if (isIncludeMessage(request, mediaType)) {
//            options = options.including(ErrorAttributeOptions.Include.MESSAGE);
//        }
//        if (isIncludeBindingErrors(request, mediaType)) {
//            options = options.including(ErrorAttributeOptions.Include.BINDING_ERRORS);
//        }
//        return options;
//        return null;
//    }
//}
