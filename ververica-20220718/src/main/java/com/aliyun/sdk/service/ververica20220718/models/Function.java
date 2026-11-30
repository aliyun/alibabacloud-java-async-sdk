// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link Function} extends {@link TeaModel}
 *
 * <p>Function</p>
 */
public class Function extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("className")
    @com.aliyun.core.annotation.Validation(required = true)
    private String className;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("functionLanguage")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionLanguage;

    @com.aliyun.core.annotation.NameInMap("functionType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionType;

    @com.aliyun.core.annotation.NameInMap("gmtModified")
    private Long gmtModified;

    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private Function(Builder builder) {
        this.className = builder.className;
        this.description = builder.description;
        this.functionLanguage = builder.functionLanguage;
        this.functionType = builder.functionType;
        this.gmtModified = builder.gmtModified;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Function create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return className
     */
    public String getClassName() {
        return this.className;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return functionLanguage
     */
    public String getFunctionLanguage() {
        return this.functionLanguage;
    }

    /**
     * @return functionType
     */
    public String getFunctionType() {
        return this.functionType;
    }

    /**
     * @return gmtModified
     */
    public Long getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder {
        private String className; 
        private String description; 
        private String functionLanguage; 
        private String functionType; 
        private Long gmtModified; 
        private String name; 

        private Builder() {
        } 

        private Builder(Function model) {
            this.className = model.className;
            this.description = model.description;
            this.functionLanguage = model.functionLanguage;
            this.functionType = model.functionType;
            this.gmtModified = model.gmtModified;
            this.name = model.name;
        } 

        /**
         * <p>The name of the function implementation class.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>com.example.flink.MyFunction</p>
         */
        public Builder className(String className) {
            this.className = className;
            return this;
        }

        /**
         * <p>The description of the function.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom function description</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>FUNCTION_LANGUAGE_INVALID: <code>FUNCTION_LANGUAGE_INVALID = 0;</code>, FUNCTION_LANGUAGE_JAVA: <code>FUNCTION_LANGUAGE_JAVA = 1;</code>, FUNCTION_LANGUAGE_SCALA: <code>FUNCTION_LANGUAGE_SCALA = 2;</code>, FUNCTION_LANGUAGE_PYTHON: <code>FUNCTION_LANGUAGE_PYTHON = 3;</code></p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FUNCTION_LANGUAGE_JAVA</p>
         */
        public Builder functionLanguage(String functionLanguage) {
            this.functionLanguage = functionLanguage;
            return this;
        }

        /**
         * <p>FUNCTION_TYPE_INVALID: <code>FUNCTION_TYPE_INVALID = 0;</code>, FUNCTION_TYPE_FLINK: <code>FUNCTION_TYPE_FLINK = 1;</code>, FUNCTION_TYPE_UNKNOWN_EXTERNAL: <code>FUNCTION_TYPE_UNKNOWN_EXTERNAL = 2;</code></p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FUNCTION_TYPE_FLINK</p>
         */
        public Builder functionType(String functionType) {
            this.functionType = functionType;
            return this;
        }

        /**
         * <p>The timestamp of the last modification of the function.</p>
         * 
         * <strong>example:</strong>
         * <p>1794225600000</p>
         */
        public Builder gmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>The name of the function.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>myFunction</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Function build() {
            return new Function(this);
        } 

    } 

}
