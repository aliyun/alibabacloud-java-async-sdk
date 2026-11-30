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
 * {@link Logging} extends {@link TeaModel}
 *
 * <p>Logging</p>
 */
public class Logging extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("log4j2ConfigurationTemplate")
    private String log4j2ConfigurationTemplate;

    @com.aliyun.core.annotation.NameInMap("log4jLoggers")
    private java.util.List<Log4jLogger> log4jLoggers;

    @com.aliyun.core.annotation.NameInMap("logReservePolicy")
    private LogReservePolicy logReservePolicy;

    @com.aliyun.core.annotation.NameInMap("loggingProfile")
    private String loggingProfile;

    private Logging(Builder builder) {
        this.log4j2ConfigurationTemplate = builder.log4j2ConfigurationTemplate;
        this.log4jLoggers = builder.log4jLoggers;
        this.logReservePolicy = builder.logReservePolicy;
        this.loggingProfile = builder.loggingProfile;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Logging create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return log4j2ConfigurationTemplate
     */
    public String getLog4j2ConfigurationTemplate() {
        return this.log4j2ConfigurationTemplate;
    }

    /**
     * @return log4jLoggers
     */
    public java.util.List<Log4jLogger> getLog4jLoggers() {
        return this.log4jLoggers;
    }

    /**
     * @return logReservePolicy
     */
    public LogReservePolicy getLogReservePolicy() {
        return this.logReservePolicy;
    }

    /**
     * @return loggingProfile
     */
    public String getLoggingProfile() {
        return this.loggingProfile;
    }

    public static final class Builder {
        private String log4j2ConfigurationTemplate; 
        private java.util.List<Log4jLogger> log4jLoggers; 
        private LogReservePolicy logReservePolicy; 
        private String loggingProfile; 

        private Builder() {
        } 

        private Builder(Logging model) {
            this.log4j2ConfigurationTemplate = model.log4j2ConfigurationTemplate;
            this.log4jLoggers = model.log4jLoggers;
            this.logReservePolicy = model.logReservePolicy;
            this.loggingProfile = model.loggingProfile;
        } 

        /**
         * <p>Custom log templates.</p>
         * 
         * <strong>example:</strong>
         * <p>xml格式文本</p>
         */
        public Builder log4j2ConfigurationTemplate(String log4j2ConfigurationTemplate) {
            this.log4j2ConfigurationTemplate = log4j2ConfigurationTemplate;
            return this;
        }

        /**
         * <p>The Log4j configuration.</p>
         */
        public Builder log4jLoggers(java.util.List<Log4jLogger> log4jLoggers) {
            this.log4jLoggers = log4jLoggers;
            return this;
        }

        /**
         * <p>The log retention policy.</p>
         */
        public Builder logReservePolicy(LogReservePolicy logReservePolicy) {
            this.logReservePolicy = logReservePolicy;
            return this;
        }

        /**
         * <p>The type of the system log template.</p>
         * <ul>
         * <li><p>default: The default template is used.</p>
         * </li>
         * <li><p>oss: Logs are delivered to Object Storage Service (OSS).</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>oss</p>
         */
        public Builder loggingProfile(String loggingProfile) {
            this.loggingProfile = loggingProfile;
            return this;
        }

        public Logging build() {
            return new Logging(this);
        } 

    } 

}
