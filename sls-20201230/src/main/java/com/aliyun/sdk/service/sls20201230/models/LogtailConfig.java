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
 * {@link LogtailConfig} extends {@link TeaModel}
 *
 * <p>LogtailConfig</p>
 */
public class LogtailConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("configName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configName;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("inputDetail")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> inputDetail;

    @com.aliyun.core.annotation.NameInMap("inputType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String inputType;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private Long lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("logSample")
    private String logSample;

    @com.aliyun.core.annotation.NameInMap("outputDetail")
    @com.aliyun.core.annotation.Validation(required = true)
    private OutputDetail outputDetail;

    @com.aliyun.core.annotation.NameInMap("outputType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String outputType;

    private LogtailConfig(Builder builder) {
        this.configName = builder.configName;
        this.createTime = builder.createTime;
        this.inputDetail = builder.inputDetail;
        this.inputType = builder.inputType;
        this.lastModifyTime = builder.lastModifyTime;
        this.logSample = builder.logSample;
        this.outputDetail = builder.outputDetail;
        this.outputType = builder.outputType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LogtailConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configName
     */
    public String getConfigName() {
        return this.configName;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return inputDetail
     */
    public java.util.Map<String, ?> getInputDetail() {
        return this.inputDetail;
    }

    /**
     * @return inputType
     */
    public String getInputType() {
        return this.inputType;
    }

    /**
     * @return lastModifyTime
     */
    public Long getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return logSample
     */
    public String getLogSample() {
        return this.logSample;
    }

    /**
     * @return outputDetail
     */
    public OutputDetail getOutputDetail() {
        return this.outputDetail;
    }

    /**
     * @return outputType
     */
    public String getOutputType() {
        return this.outputType;
    }

    public static final class Builder {
        private String configName; 
        private Long createTime; 
        private java.util.Map<String, ?> inputDetail; 
        private String inputType; 
        private Long lastModifyTime; 
        private String logSample; 
        private OutputDetail outputDetail; 
        private String outputType; 

        private Builder() {
        } 

        private Builder(LogtailConfig model) {
            this.configName = model.configName;
            this.createTime = model.createTime;
            this.inputDetail = model.inputDetail;
            this.inputType = model.inputType;
            this.lastModifyTime = model.lastModifyTime;
            this.logSample = model.logSample;
            this.outputDetail = model.outputDetail;
            this.outputType = model.outputType;
        } 

        /**
         * <p>The name of the Logtail configuration. The name must be unique within the project to which the configuration belongs. The name cannot be modified after the Logtail configuration is created. Naming rules:</p>
         * <ul>
         * <li>The name can contain only lowercase letters, digits, hyphens (-), and underscores (_).</li>
         * <li>The name must start and end with a lowercase letter or digit.</li>
         * <li>The name must be 2 to 128 characters in length.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-config</p>
         */
        public Builder configName(String configName) {
            this.configName = configName;
            return this;
        }

        /**
         * <p>The time when the Logtail configuration was created. This value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1655176807</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The configuration of the log input. For more information, see <a href="https://help.aliyun.com/document_detail/29058.html">inputDetail parameter description</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;logType&quot;: &quot;common_reg_log&quot;, &quot;logPath&quot;: &quot;/var/log/httpd/&quot;, &quot;filePattern&quot;: &quot;access*.log&quot;, &quot;localStorage&quot;: true, &quot;timeFormat&quot;: &quot;%Y/%m/%d %H:%M:%S&quot;, &quot;logBeginRegex&quot;: &quot;.*&quot;, &quot;regex&quot;: &quot;(\w+)(\s+)&quot;, &quot;key&quot; :[&quot;key1&quot;, &quot;key2&quot;], &quot;filterKey&quot;:[&quot;key1&quot;], &quot;filterRegex&quot;:[&quot;regex1&quot;], &quot;fileEncoding&quot;:&quot;utf8&quot;, &quot;topicFormat&quot;: &quot;none&quot;</p>
         */
        public Builder inputDetail(java.util.Map<String, ?> inputDetail) {
            this.inputDetail = inputDetail;
            return this;
        }

        /**
         * <p>The method of log input. Valid values:</p>
         * <ul>
         * <li><strong>plugin</strong>: Collects logs such as MySQL Binlog by using Logtail plugins.</li>
         * <li><strong>file</strong>: Collects logs from text files by using fixed modes such as regex mode and separator mode.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>file</p>
         */
        public Builder inputType(String inputType) {
            this.inputType = inputType;
            return this;
        }

        /**
         * <p>The time when the Logtail configuration was last updated. This value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1655176807</p>
         */
        public Builder lastModifyTime(Long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The log sample.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-06-14 11:13:29.796 | DEBUG    | <strong>main</strong>:<module>:1 - hello world</p>
         */
        public Builder logSample(String logSample) {
            this.logSample = logSample;
            return this;
        }

        /**
         * <p>The configuration of the log output. For more information, see <a href="https://help.aliyun.com/document_detail/29058.html">outputDetail parameter description</a>.</p>
         * <p>This parameter is required.</p>
         */
        public Builder outputDetail(OutputDetail outputDetail) {
            this.outputDetail = outputDetail;
            return this;
        }

        /**
         * <p>The method of log output. Only LogService is supported, which means data can only be uploaded to Simple Log Service.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>LogService</p>
         */
        public Builder outputType(String outputType) {
            this.outputType = outputType;
            return this;
        }

        public LogtailConfig build() {
            return new LogtailConfig(this);
        } 

    } 

    /**
     * 
     * {@link LogtailConfig} extends {@link TeaModel}
     *
     * <p>LogtailConfig</p>
     */
    public static class OutputDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endpoint")
        @com.aliyun.core.annotation.Validation(required = true)
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("logstoreName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String logstoreName;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("telemetryType")
        private String telemetryType;

        private OutputDetail(Builder builder) {
            this.endpoint = builder.endpoint;
            this.logstoreName = builder.logstoreName;
            this.region = builder.region;
            this.telemetryType = builder.telemetryType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutputDetail create() {
            return builder().build();
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return logstoreName
         */
        public String getLogstoreName() {
            return this.logstoreName;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return telemetryType
         */
        public String getTelemetryType() {
            return this.telemetryType;
        }

        public static final class Builder {
            private String endpoint; 
            private String logstoreName; 
            private String region; 
            private String telemetryType; 

            private Builder() {
            } 

            private Builder(OutputDetail model) {
                this.endpoint = model.endpoint;
                this.logstoreName = model.logstoreName;
                this.region = model.region;
                this.telemetryType = model.telemetryType;
            } 

            /**
             * <p>The endpoint. For more information, see <a href="https://help.aliyun.com/document_detail/29008.html">Endpoints</a>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-intranet.log.aliyuncs.com</p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The Logstore name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>test-logstore</p>
             */
            public Builder logstoreName(String logstoreName) {
                this.logstoreName = logstoreName;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The observable data type of the destination Logstore.</p>
             * 
             * <strong>example:</strong>
             * <p>logs</p>
             */
            public Builder telemetryType(String telemetryType) {
                this.telemetryType = telemetryType;
                return this;
            }

            public OutputDetail build() {
                return new OutputDetail(this);
            } 

        } 

    }
}
