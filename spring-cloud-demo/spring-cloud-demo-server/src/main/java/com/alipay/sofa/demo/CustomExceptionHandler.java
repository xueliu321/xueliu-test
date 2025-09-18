package com.alipay.sofa.demo;

/**
 * @author xueliu
 * @version CustomExceptionHandler.java, v 0.1 2024/8/27 19:00 xueliu Exp $
 */

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.lang.Nullable;


//public class CustomExceptionHandler implements HandlerExceptionResolver {
//
//    @Override
//    @Nullable
//    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response,
//                                         @Nullable Object handler, Exception ex) {
//        // 判断异常类型是否为SofaFilterRuntimeException
//        if (ex instanceof SofaFilterRuntimeException) {
//            // 处理SofaFilterRuntimeException异常
//            // 例如：‌设置特定的HTTP状态码，‌或跳转到特定的错误页面
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//            ModelAndView modelAndView = new ModelAndView();
//            modelAndView.addObject("errorMessage", "SofaFilterRuntimeException occurred");
//            modelAndView.setViewName("error");
//            return modelAndView;
//        }
//        // 对于其他类型的异常，‌返回null，‌表示不进行特殊处理，‌继续沿用默认的异常处理流程
//        return null;
//    }
//}

