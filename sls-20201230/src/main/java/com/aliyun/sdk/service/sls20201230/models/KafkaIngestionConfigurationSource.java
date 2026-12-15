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
 * {@link KafkaIngestionConfigurationSource} extends {@link TeaModel}
 *
 * <p>KafkaIngestionConfigurationSource</p>
 */
public class KafkaIngestionConfigurationSource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("bootstrapServers")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bootstrapServers;

    @com.aliyun.core.annotation.NameInMap("communication")
    private String communication;

    @com.aliyun.core.annotation.NameInMap("consumerGroup")
    private String consumerGroup;

    @com.aliyun.core.annotation.NameInMap("defaultTimeSource")
    private String defaultTimeSource;

    @com.aliyun.core.annotation.NameInMap("enableSlsContext")
    private Boolean enableSlsContext;

    @com.aliyun.core.annotation.NameInMap("enableVpcNat")
    private Boolean enableVpcNat;

    @com.aliyun.core.annotation.NameInMap("encoding")
    @com.aliyun.core.annotation.Validation(required = true)
    private String encoding;

    @com.aliyun.core.annotation.NameInMap("format")
    private java.util.Map<String, ?> format;

    @com.aliyun.core.annotation.NameInMap("fromPosition")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fromPosition;

    @com.aliyun.core.annotation.NameInMap("nameResolutions")
    private String nameResolutions;

    @com.aliyun.core.annotation.NameInMap("parseArray")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean parseArray;

    @com.aliyun.core.annotation.NameInMap("processorId")
    private String processorId;

    @com.aliyun.core.annotation.NameInMap("securityGroups")
    private String securityGroups;

    @com.aliyun.core.annotation.NameInMap("timeField")
    private String timeField;

    @com.aliyun.core.annotation.NameInMap("timeFormat")
    private String timeFormat;

    @com.aliyun.core.annotation.NameInMap("timePattern")
    private String timePattern;

    @com.aliyun.core.annotation.NameInMap("timeZone")
    private String timeZone;

    @com.aliyun.core.annotation.NameInMap("topics")
    @com.aliyun.core.annotation.Validation(required = true)
    private String topics;

    @com.aliyun.core.annotation.NameInMap("valueType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String valueType;

    @com.aliyun.core.annotation.NameInMap("vpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("vswitchId")
    private String vswitchId;

    private KafkaIngestionConfigurationSource(Builder builder) {
        this.bootstrapServers = builder.bootstrapServers;
        this.communication = builder.communication;
        this.consumerGroup = builder.consumerGroup;
        this.defaultTimeSource = builder.defaultTimeSource;
        this.enableSlsContext = builder.enableSlsContext;
        this.enableVpcNat = builder.enableVpcNat;
        this.encoding = builder.encoding;
        this.format = builder.format;
        this.fromPosition = builder.fromPosition;
        this.nameResolutions = builder.nameResolutions;
        this.parseArray = builder.parseArray;
        this.processorId = builder.processorId;
        this.securityGroups = builder.securityGroups;
        this.timeField = builder.timeField;
        this.timeFormat = builder.timeFormat;
        this.timePattern = builder.timePattern;
        this.timeZone = builder.timeZone;
        this.topics = builder.topics;
        this.valueType = builder.valueType;
        this.vpcId = builder.vpcId;
        this.vswitchId = builder.vswitchId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static KafkaIngestionConfigurationSource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bootstrapServers
     */
    public String getBootstrapServers() {
        return this.bootstrapServers;
    }

    /**
     * @return communication
     */
    public String getCommunication() {
        return this.communication;
    }

    /**
     * @return consumerGroup
     */
    public String getConsumerGroup() {
        return this.consumerGroup;
    }

    /**
     * @return defaultTimeSource
     */
    public String getDefaultTimeSource() {
        return this.defaultTimeSource;
    }

    /**
     * @return enableSlsContext
     */
    public Boolean getEnableSlsContext() {
        return this.enableSlsContext;
    }

    /**
     * @return enableVpcNat
     */
    public Boolean getEnableVpcNat() {
        return this.enableVpcNat;
    }

    /**
     * @return encoding
     */
    public String getEncoding() {
        return this.encoding;
    }

    /**
     * @return format
     */
    public java.util.Map<String, ?> getFormat() {
        return this.format;
    }

    /**
     * @return fromPosition
     */
    public String getFromPosition() {
        return this.fromPosition;
    }

    /**
     * @return nameResolutions
     */
    public String getNameResolutions() {
        return this.nameResolutions;
    }

    /**
     * @return parseArray
     */
    public Boolean getParseArray() {
        return this.parseArray;
    }

    /**
     * @return processorId
     */
    public String getProcessorId() {
        return this.processorId;
    }

    /**
     * @return securityGroups
     */
    public String getSecurityGroups() {
        return this.securityGroups;
    }

    /**
     * @return timeField
     */
    public String getTimeField() {
        return this.timeField;
    }

    /**
     * @return timeFormat
     */
    public String getTimeFormat() {
        return this.timeFormat;
    }

    /**
     * @return timePattern
     */
    public String getTimePattern() {
        return this.timePattern;
    }

    /**
     * @return timeZone
     */
    public String getTimeZone() {
        return this.timeZone;
    }

    /**
     * @return topics
     */
    public String getTopics() {
        return this.topics;
    }

    /**
     * @return valueType
     */
    public String getValueType() {
        return this.valueType;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return vswitchId
     */
    public String getVswitchId() {
        return this.vswitchId;
    }

    public static final class Builder {
        private String bootstrapServers; 
        private String communication; 
        private String consumerGroup; 
        private String defaultTimeSource; 
        private Boolean enableSlsContext; 
        private Boolean enableVpcNat; 
        private String encoding; 
        private java.util.Map<String, ?> format; 
        private String fromPosition; 
        private String nameResolutions; 
        private Boolean parseArray; 
        private String processorId; 
        private String securityGroups; 
        private String timeField; 
        private String timeFormat; 
        private String timePattern; 
        private String timeZone; 
        private String topics; 
        private String valueType; 
        private String vpcId; 
        private String vswitchId; 

        private Builder() {
        } 

        private Builder(KafkaIngestionConfigurationSource model) {
            this.bootstrapServers = model.bootstrapServers;
            this.communication = model.communication;
            this.consumerGroup = model.consumerGroup;
            this.defaultTimeSource = model.defaultTimeSource;
            this.enableSlsContext = model.enableSlsContext;
            this.enableVpcNat = model.enableVpcNat;
            this.encoding = model.encoding;
            this.format = model.format;
            this.fromPosition = model.fromPosition;
            this.nameResolutions = model.nameResolutions;
            this.parseArray = model.parseArray;
            this.processorId = model.processorId;
            this.securityGroups = model.securityGroups;
            this.timeField = model.timeField;
            this.timeFormat = model.timeFormat;
            this.timePattern = model.timePattern;
            this.timeZone = model.timeZone;
            this.topics = model.topics;
            this.valueType = model.valueType;
            this.vpcId = model.vpcId;
            this.vswitchId = model.vswitchId;
        } 

        /**
         * <p>The bootstrap servers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.28:9092</p>
         */
        public Builder bootstrapServers(String bootstrapServers) {
            this.bootstrapServers = bootstrapServers;
            return this;
        }

        /**
         * <p>The communication protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>{     &quot;protocol&quot;:&quot;SASL_PLAINTEXT&quot;,      &quot;sasl&quot;:{         &quot;mechanism&quot;:&quot;PLAIN&quot;,         &quot;username&quot;:&quot;用户名&quot;,         &quot;password&quot;:&quot;密码&quot;     } }</p>
         */
        public Builder communication(String communication) {
            this.communication = communication;
            return this;
        }

        /**
         * <p>The consumer group.</p>
         * 
         * <strong>example:</strong>
         * <p>consumer</p>
         */
        public Builder consumerGroup(String consumerGroup) {
            this.consumerGroup = consumerGroup;
            return this;
        }

        /**
         * <p>The default time source.</p>
         * 
         * <strong>example:</strong>
         * <p>system,kafka</p>
         */
        public Builder defaultTimeSource(String defaultTimeSource) {
            this.defaultTimeSource = defaultTimeSource;
            return this;
        }

        /**
         * <p>Specifies whether to enable the log context.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableSlsContext(Boolean enableSlsContext) {
            this.enableSlsContext = enableSlsContext;
            return this;
        }

        /**
         * <p>Specifies whether to use VPC NAT.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableVpcNat(Boolean enableVpcNat) {
            this.enableVpcNat = enableVpcNat;
            return this;
        }

        /**
         * <p>The encoding format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>UTF-8</p>
         */
        public Builder encoding(String encoding) {
            this.encoding = encoding;
            return this;
        }

        /**
         * <p>The format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;: &quot;line&quot;}</p>
         */
        public Builder format(java.util.Map<String, ?> format) {
            this.format = format;
            return this;
        }

        /**
         * <p>The start position.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>earliest,latest</p>
         */
        public Builder fromPosition(String fromPosition) {
            this.fromPosition = fromPosition;
            return this;
        }

        /**
         * <p>The private domain resolution.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;hostname&quot;: &quot;192.168.1.28&quot;}</p>
         */
        public Builder nameResolutions(String nameResolutions) {
            this.nameResolutions = nameResolutions;
            return this;
        }

        /**
         * <p>Specifies whether to parse array elements.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder parseArray(Boolean parseArray) {
            this.parseArray = parseArray;
            return this;
        }

        /**
         * <p>The write processor ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-processor-1756802123-953901</p>
         */
        public Builder processorId(String processorId) {
            this.processorId = processorId;
            return this;
        }

        /**
         * <p>The security groups.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1a2b3c4d5e6f7g8h9i</p>
         */
        public Builder securityGroups(String securityGroups) {
            this.securityGroups = securityGroups;
            return this;
        }

        /**
         * <p>The time field.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>time</strong></p>
         */
        public Builder timeField(String timeField) {
            this.timeField = timeField;
            return this;
        }

        /**
         * <p>The time field format.</p>
         * 
         * <strong>example:</strong>
         * <p>epoch</p>
         */
        public Builder timeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }

        /**
         * <p>The regular expression for time extraction.</p>
         * 
         * <strong>example:</strong>
         * <p>\d{4}-\d{2}-\d{2} \d{2}:\d{2}:\d{2}</p>
         */
        public Builder timePattern(String timePattern) {
            this.timePattern = timePattern;
            return this;
        }

        /**
         * <p>The time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        /**
         * <p>The topic list.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>topic1,topic2</p>
         */
        public Builder topics(String topics) {
            this.topics = topics;
            return this;
        }

        /**
         * <p>The data format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>text,json</p>
         */
        public Builder valueType(String valueType) {
            this.valueType = valueType;
            return this;
        }

        /**
         * <p>vpcId</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp178xadwc8rhkdby155r</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>Vswitch Id</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1a2b3c4d5e6f7g8h9i</p>
         */
        public Builder vswitchId(String vswitchId) {
            this.vswitchId = vswitchId;
            return this;
        }

        public KafkaIngestionConfigurationSource build() {
            return new KafkaIngestionConfigurationSource(this);
        } 

    } 

}
