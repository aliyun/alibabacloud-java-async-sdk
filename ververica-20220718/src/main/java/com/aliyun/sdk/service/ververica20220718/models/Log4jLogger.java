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
 * {@link Log4jLogger} extends {@link TeaModel}
 *
 * <p>Log4jLogger</p>
 */
public class Log4jLogger extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("loggerLevel")
    private String loggerLevel;

    @com.aliyun.core.annotation.NameInMap("loggerName")
    private String loggerName;

    private Log4jLogger(Builder builder) {
        this.loggerLevel = builder.loggerLevel;
        this.loggerName = builder.loggerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Log4jLogger create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return loggerLevel
     */
    public String getLoggerLevel() {
        return this.loggerLevel;
    }

    /**
     * @return loggerName
     */
    public String getLoggerName() {
        return this.loggerName;
    }

    public static final class Builder {
        private String loggerLevel; 
        private String loggerName; 

        private Builder() {
        } 

        private Builder(Log4jLogger model) {
            this.loggerLevel = model.loggerLevel;
            this.loggerName = model.loggerName;
        } 

        /**
         * <p>The level of the output log.</p>
         * 
         * <strong>example:</strong>
         * <p>ERROR</p>
         */
        public Builder loggerLevel(String loggerLevel) {
            this.loggerLevel = loggerLevel;
            return this;
        }

        /**
         * <p>The name of the class of the output log.</p>
         * 
         * <strong>example:</strong>
         * <p>StdOutErrConsoleAppender</p>
         */
        public Builder loggerName(String loggerName) {
            this.loggerName = loggerName;
            return this;
        }

        public Log4jLogger build() {
            return new Log4jLogger(this);
        } 

    } 

}
