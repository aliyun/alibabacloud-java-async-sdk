// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ETLConfiguration} extends {@link TeaModel}
 *
 * <p>ETLConfiguration</p>
 */
public class ETLConfiguration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("accessKeyId")
    @Deprecated
    private String accessKeyId;

    @com.aliyun.core.annotation.NameInMap("accessKeySecret")
    @Deprecated
    private String accessKeySecret;

    @com.aliyun.core.annotation.NameInMap("fromTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long fromTime;

    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.NameInMap("parameters")
    private java.util.Map<String, ?> parameters;

    @com.aliyun.core.annotation.NameInMap("roleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleArn;

    @com.aliyun.core.annotation.NameInMap("script")
    @com.aliyun.core.annotation.Validation(required = true)
    private String script;

    @com.aliyun.core.annotation.NameInMap("sinks")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<ETLConfigurationSink> sinks;

    @com.aliyun.core.annotation.NameInMap("toTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long toTime;

    private ETLConfiguration(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.accessKeySecret = builder.accessKeySecret;
        this.fromTime = builder.fromTime;
        this.lang = builder.lang;
        this.logstore = builder.logstore;
        this.parameters = builder.parameters;
        this.roleArn = builder.roleArn;
        this.script = builder.script;
        this.sinks = builder.sinks;
        this.toTime = builder.toTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ETLConfiguration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessKeyId
     */
    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    /**
     * @return accessKeySecret
     */
    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    /**
     * @return fromTime
     */
    public Long getFromTime() {
        return this.fromTime;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return parameters
     */
    public java.util.Map<String, ?> getParameters() {
        return this.parameters;
    }

    /**
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return script
     */
    public String getScript() {
        return this.script;
    }

    /**
     * @return sinks
     */
    public java.util.List<ETLConfigurationSink> getSinks() {
        return this.sinks;
    }

    /**
     * @return toTime
     */
    public Long getToTime() {
        return this.toTime;
    }

    public static final class Builder {
        private String accessKeyId; 
        private String accessKeySecret; 
        private Long fromTime; 
        private String lang; 
        private String logstore; 
        private java.util.Map<String, ?> parameters; 
        private String roleArn; 
        private String script; 
        private java.util.List<ETLConfigurationSink> sinks; 
        private Long toTime; 

        private Builder() {
        } 

        private Builder(ETLConfiguration model) {
            this.accessKeyId = model.accessKeyId;
            this.accessKeySecret = model.accessKeySecret;
            this.fromTime = model.fromTime;
            this.lang = model.lang;
            this.logstore = model.logstore;
            this.parameters = model.parameters;
            this.roleArn = model.roleArn;
            this.script = model.script;
            this.sinks = model.sinks;
            this.toTime = model.toTime;
        } 

        /**
         * <p>The AccessKey ID authorized to read the source Logstore. This parameter is required. Enter an empty string when you use role-based authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>W1exxxxxxxxxiEv9QHtuwfkP</p>
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * <p>The AccessKey Secret authorized to read the source Logstore. This parameter is required. Enter an empty string when you use role-based authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxxxxxxxxx</p>
         */
        public Builder accessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
            return this;
        }

        /**
         * <p>The start timestamp for data transformation, accurate to seconds. This parameter is required. Enter 0 to start consumption from the earliest log received in the source Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder fromTime(Long fromTime) {
            this.fromTime = fromTime;
            return this;
        }

        /**
         * <p>The data transformation syntax type.</p>
         * 
         * <strong>example:</strong>
         * <p>SPL</p>
         */
        public Builder lang(String lang) {
            this.lang = lang;
            return this;
        }

        /**
         * <p>The name of the source Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The advanced parameter settings.</p>
         * 
         * <strong>example:</strong>
         * <p>config.vpc.vpc_id.test1：vpc-uf6mskb0b****n9yj</p>
         */
        public Builder parameters(java.util.Map<String, ?> parameters) {
            this.parameters = parameters;
            return this;
        }

        /**
         * <p>The ARN of the role authorized to read the source Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::13234:role/logtarget</p>
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The transformation script.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| extend key=&quot;value&quot;</li>
         * </ul>
         */
        public Builder script(String script) {
            this.script = script;
            return this;
        }

        /**
         * <p>The list of destinations for transformation results.</p>
         * <p>This parameter is required.</p>
         */
        public Builder sinks(java.util.List<ETLConfigurationSink> sinks) {
            this.sinks = sinks;
            return this;
        }

        /**
         * <p>The end timestamp for data transformation, accurate to seconds. This parameter is required. Enter 0 to continue consumption until it is manually stopped.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder toTime(Long toTime) {
            this.toTime = toTime;
            return this;
        }

        public ETLConfiguration build() {
            return new ETLConfiguration(this);
        } 

    } 

}
