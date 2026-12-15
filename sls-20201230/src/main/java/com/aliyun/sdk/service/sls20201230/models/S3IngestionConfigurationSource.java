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
 * {@link S3IngestionConfigurationSource} extends {@link TeaModel}
 *
 * <p>S3IngestionConfigurationSource</p>
 */
public class S3IngestionConfigurationSource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("advancedParameters")
    private java.util.Map<String, ?> advancedParameters;

    @com.aliyun.core.annotation.NameInMap("awsAccessKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String awsAccessKey;

    @com.aliyun.core.annotation.NameInMap("awsAccessKeySecret")
    @com.aliyun.core.annotation.Validation(required = true)
    private String awsAccessKeySecret;

    @com.aliyun.core.annotation.NameInMap("awsRegion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String awsRegion;

    @com.aliyun.core.annotation.NameInMap("awsSQSQueueUrl")
    private String awsSQSQueueUrl;

    @com.aliyun.core.annotation.NameInMap("awsUseSQS")
    private Boolean awsUseSQS;

    @com.aliyun.core.annotation.NameInMap("bucket")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucket;

    @com.aliyun.core.annotation.NameInMap("cloudFrontEndpoint")
    private String cloudFrontEndpoint;

    @com.aliyun.core.annotation.NameInMap("cloudFrontToken")
    private String cloudFrontToken;

    @com.aliyun.core.annotation.NameInMap("compressionCodec")
    @com.aliyun.core.annotation.Validation(required = true)
    private String compressionCodec;

    @com.aliyun.core.annotation.NameInMap("encoding")
    @com.aliyun.core.annotation.Validation(required = true)
    private String encoding;

    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("endpoint")
    private String endpoint;

    @com.aliyun.core.annotation.NameInMap("format")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> format;

    @com.aliyun.core.annotation.NameInMap("interval")
    @com.aliyun.core.annotation.Validation(required = true)
    private String interval;

    @com.aliyun.core.annotation.NameInMap("pattern")
    private String pattern;

    @com.aliyun.core.annotation.NameInMap("prefix")
    private String prefix;

    @com.aliyun.core.annotation.NameInMap("processorId")
    private String processorId;

    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.NameInMap("tagPackId")
    private Boolean tagPackId;

    @com.aliyun.core.annotation.NameInMap("timeField")
    private String timeField;

    @com.aliyun.core.annotation.NameInMap("timeFormat")
    private String timeFormat;

    @com.aliyun.core.annotation.NameInMap("timePattern")
    private String timePattern;

    @com.aliyun.core.annotation.NameInMap("timeZone")
    private String timeZone;

    @com.aliyun.core.annotation.NameInMap("useAwsSQSOnly")
    private Boolean useAwsSQSOnly;

    @com.aliyun.core.annotation.NameInMap("useCloudFront")
    private Boolean useCloudFront;

    private S3IngestionConfigurationSource(Builder builder) {
        this.advancedParameters = builder.advancedParameters;
        this.awsAccessKey = builder.awsAccessKey;
        this.awsAccessKeySecret = builder.awsAccessKeySecret;
        this.awsRegion = builder.awsRegion;
        this.awsSQSQueueUrl = builder.awsSQSQueueUrl;
        this.awsUseSQS = builder.awsUseSQS;
        this.bucket = builder.bucket;
        this.cloudFrontEndpoint = builder.cloudFrontEndpoint;
        this.cloudFrontToken = builder.cloudFrontToken;
        this.compressionCodec = builder.compressionCodec;
        this.encoding = builder.encoding;
        this.endTime = builder.endTime;
        this.endpoint = builder.endpoint;
        this.format = builder.format;
        this.interval = builder.interval;
        this.pattern = builder.pattern;
        this.prefix = builder.prefix;
        this.processorId = builder.processorId;
        this.startTime = builder.startTime;
        this.tagPackId = builder.tagPackId;
        this.timeField = builder.timeField;
        this.timeFormat = builder.timeFormat;
        this.timePattern = builder.timePattern;
        this.timeZone = builder.timeZone;
        this.useAwsSQSOnly = builder.useAwsSQSOnly;
        this.useCloudFront = builder.useCloudFront;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static S3IngestionConfigurationSource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advancedParameters
     */
    public java.util.Map<String, ?> getAdvancedParameters() {
        return this.advancedParameters;
    }

    /**
     * @return awsAccessKey
     */
    public String getAwsAccessKey() {
        return this.awsAccessKey;
    }

    /**
     * @return awsAccessKeySecret
     */
    public String getAwsAccessKeySecret() {
        return this.awsAccessKeySecret;
    }

    /**
     * @return awsRegion
     */
    public String getAwsRegion() {
        return this.awsRegion;
    }

    /**
     * @return awsSQSQueueUrl
     */
    public String getAwsSQSQueueUrl() {
        return this.awsSQSQueueUrl;
    }

    /**
     * @return awsUseSQS
     */
    public Boolean getAwsUseSQS() {
        return this.awsUseSQS;
    }

    /**
     * @return bucket
     */
    public String getBucket() {
        return this.bucket;
    }

    /**
     * @return cloudFrontEndpoint
     */
    public String getCloudFrontEndpoint() {
        return this.cloudFrontEndpoint;
    }

    /**
     * @return cloudFrontToken
     */
    public String getCloudFrontToken() {
        return this.cloudFrontToken;
    }

    /**
     * @return compressionCodec
     */
    public String getCompressionCodec() {
        return this.compressionCodec;
    }

    /**
     * @return encoding
     */
    public String getEncoding() {
        return this.encoding;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return format
     */
    public java.util.Map<String, ?> getFormat() {
        return this.format;
    }

    /**
     * @return interval
     */
    public String getInterval() {
        return this.interval;
    }

    /**
     * @return pattern
     */
    public String getPattern() {
        return this.pattern;
    }

    /**
     * @return prefix
     */
    public String getPrefix() {
        return this.prefix;
    }

    /**
     * @return processorId
     */
    public String getProcessorId() {
        return this.processorId;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return tagPackId
     */
    public Boolean getTagPackId() {
        return this.tagPackId;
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
     * @return useAwsSQSOnly
     */
    public Boolean getUseAwsSQSOnly() {
        return this.useAwsSQSOnly;
    }

    /**
     * @return useCloudFront
     */
    public Boolean getUseCloudFront() {
        return this.useCloudFront;
    }

    public static final class Builder {
        private java.util.Map<String, ?> advancedParameters; 
        private String awsAccessKey; 
        private String awsAccessKeySecret; 
        private String awsRegion; 
        private String awsSQSQueueUrl; 
        private Boolean awsUseSQS; 
        private String bucket; 
        private String cloudFrontEndpoint; 
        private String cloudFrontToken; 
        private String compressionCodec; 
        private String encoding; 
        private Long endTime; 
        private String endpoint; 
        private java.util.Map<String, ?> format; 
        private String interval; 
        private String pattern; 
        private String prefix; 
        private String processorId; 
        private Long startTime; 
        private Boolean tagPackId; 
        private String timeField; 
        private String timeFormat; 
        private String timePattern; 
        private String timeZone; 
        private Boolean useAwsSQSOnly; 
        private Boolean useCloudFront; 

        private Builder() {
        } 

        private Builder(S3IngestionConfigurationSource model) {
            this.advancedParameters = model.advancedParameters;
            this.awsAccessKey = model.awsAccessKey;
            this.awsAccessKeySecret = model.awsAccessKeySecret;
            this.awsRegion = model.awsRegion;
            this.awsSQSQueueUrl = model.awsSQSQueueUrl;
            this.awsUseSQS = model.awsUseSQS;
            this.bucket = model.bucket;
            this.cloudFrontEndpoint = model.cloudFrontEndpoint;
            this.cloudFrontToken = model.cloudFrontToken;
            this.compressionCodec = model.compressionCodec;
            this.encoding = model.encoding;
            this.endTime = model.endTime;
            this.endpoint = model.endpoint;
            this.format = model.format;
            this.interval = model.interval;
            this.pattern = model.pattern;
            this.prefix = model.prefix;
            this.processorId = model.processorId;
            this.startTime = model.startTime;
            this.tagPackId = model.tagPackId;
            this.timeField = model.timeField;
            this.timeFormat = model.timeFormat;
            this.timePattern = model.timePattern;
            this.timeZone = model.timeZone;
            this.useAwsSQSOnly = model.useAwsSQSOnly;
            this.useCloudFront = model.useCloudFront;
        } 

        /**
         * <p>The advanced parameter settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;: &quot;value&quot;}</p>
         */
        public Builder advancedParameters(java.util.Map<String, ?> advancedParameters) {
            this.advancedParameters = advancedParameters;
            return this;
        }

        /**
         * <p>aws access key</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AKIxxxxxxxxxxYJE</p>
         */
        public Builder awsAccessKey(String awsAccessKey) {
            this.awsAccessKey = awsAccessKey;
            return this;
        }

        /**
         * <p>aws access key secret</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123xxxxxxxxxxfjf</p>
         */
        public Builder awsAccessKeySecret(String awsAccessKeySecret) {
            this.awsAccessKeySecret = awsAccessKeySecret;
            return this;
        }

        /**
         * <p>s3 region</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-northeast-1</p>
         */
        public Builder awsRegion(String awsRegion) {
            this.awsRegion = awsRegion;
            return this;
        }

        /**
         * <p>sqs queue url</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://sqs.ap-northeast-1.amazonaws.com/123456788/chifan">https://sqs.ap-northeast-1.amazonaws.com/123456788/chifan</a></p>
         */
        public Builder awsSQSQueueUrl(String awsSQSQueueUrl) {
            this.awsSQSQueueUrl = awsSQSQueueUrl;
            return this;
        }

        /**
         * <p>Specifies whether to use SQS.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder awsUseSQS(Boolean awsUseSQS) {
            this.awsUseSQS = awsUseSQS;
            return this;
        }

        /**
         * <p>s3 bucket</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s3bucket</p>
         */
        public Builder bucket(String bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * <p>cloudFront endpoint</p>
         * 
         * <strong>example:</strong>
         * <p>dtfsb7voqy76q.cloudfront.net</p>
         */
        public Builder cloudFrontEndpoint(String cloudFrontEndpoint) {
            this.cloudFrontEndpoint = cloudFrontEndpoint;
            return this;
        }

        /**
         * <p>token</p>
         * 
         * <strong>example:</strong>
         * <p>@test-s3-access/ABS</p>
         */
        public Builder cloudFrontToken(String cloudFrontToken) {
            this.cloudFrontToken = cloudFrontToken;
            return this;
        }

        /**
         * <p>The compression type. Valid values: none, snappy, and gzip.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        public Builder compressionCodec(String compressionCodec) {
            this.compressionCodec = compressionCodec;
            return this;
        }

        /**
         * <p>The encoding type.</p>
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
         * <p>The files modified before a specific time.</p>
         * 
         * <strong>example:</strong>
         * <p>1714360481</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>s3 endpoint</p>
         * 
         * <strong>example:</strong>
         * <p>s3.us-east-1.amazonaws.com</p>
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>The format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;: &quot;line&quot;}</p>
         */
        public Builder format(java.util.Map<String, ?> format) {
            this.format = format;
            return this;
        }

        /**
         * <p>The interval for checking new files.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30m</p>
         */
        public Builder interval(String interval) {
            this.interval = interval;
            return this;
        }

        /**
         * <p>The regex filter for file paths.</p>
         * 
         * <strong>example:</strong>
         * <p>.*</p>
         */
        public Builder pattern(String pattern) {
            this.pattern = pattern;
            return this;
        }

        /**
         * <p>The prefix filter for file paths.</p>
         * 
         * <strong>example:</strong>
         * <p>prefix</p>
         */
        public Builder prefix(String prefix) {
            this.prefix = prefix;
            return this;
        }

        /**
         * <p>The ID of the write processor.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-processor-1756802123-953901</p>
         */
        public Builder processorId(String processorId) {
            this.processorId = processorId;
            return this;
        }

        /**
         * <p>The files modified after a specific time.</p>
         * 
         * <strong>example:</strong>
         * <p>1714274081</p>
         */
        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>Specifies whether contextual browsing is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder tagPackId(Boolean tagPackId) {
            this.tagPackId = tagPackId;
            return this;
        }

        /**
         * <p>The time field to extract.</p>
         * 
         * <strong>example:</strong>
         * <p><strong>time</strong></p>
         */
        public Builder timeField(String timeField) {
            this.timeField = timeField;
            return this;
        }

        /**
         * <p>The format of the time field.</p>
         * 
         * <strong>example:</strong>
         * <p>yyyy-MM-dd HH:mm:ss</p>
         */
        public Builder timeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }

        /**
         * <p>The regex used to extract the time.</p>
         * 
         * <strong>example:</strong>
         * <p>[0-9]{0,2}/[0-9a-zA-Z]+/[0-9:,]+</p>
         */
        public Builder timePattern(String timePattern) {
            this.timePattern = timePattern;
            return this;
        }

        /**
         * <p>The partition of the time field.</p>
         * 
         * <strong>example:</strong>
         * <p>GMT+08:00</p>
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        /**
         * <p>Specifies whether to use only SQS to fetch new files.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder useAwsSQSOnly(Boolean useAwsSQSOnly) {
            this.useAwsSQSOnly = useAwsSQSOnly;
            return this;
        }

        /**
         * <p>Specifies whether to use CloudFront.</p>
         */
        public Builder useCloudFront(Boolean useCloudFront) {
            this.useCloudFront = useCloudFront;
            return this;
        }

        public S3IngestionConfigurationSource build() {
            return new S3IngestionConfigurationSource(this);
        } 

    } 

}
