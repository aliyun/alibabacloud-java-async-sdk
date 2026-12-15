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
 * {@link AzureBlobIngestionConfigurationSource} extends {@link TeaModel}
 *
 * <p>AzureBlobIngestionConfigurationSource</p>
 */
public class AzureBlobIngestionConfigurationSource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("accountKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountKey;

    @com.aliyun.core.annotation.NameInMap("accountName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountName;

    @com.aliyun.core.annotation.NameInMap("advancedParameters")
    private java.util.Map<String, ?> advancedParameters;

    @com.aliyun.core.annotation.NameInMap("compressionCodec")
    @com.aliyun.core.annotation.Validation(required = true)
    private String compressionCodec;

    @com.aliyun.core.annotation.NameInMap("containerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String containerName;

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

    private AzureBlobIngestionConfigurationSource(Builder builder) {
        this.accountKey = builder.accountKey;
        this.accountName = builder.accountName;
        this.advancedParameters = builder.advancedParameters;
        this.compressionCodec = builder.compressionCodec;
        this.containerName = builder.containerName;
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AzureBlobIngestionConfigurationSource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountKey
     */
    public String getAccountKey() {
        return this.accountKey;
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return advancedParameters
     */
    public java.util.Map<String, ?> getAdvancedParameters() {
        return this.advancedParameters;
    }

    /**
     * @return compressionCodec
     */
    public String getCompressionCodec() {
        return this.compressionCodec;
    }

    /**
     * @return containerName
     */
    public String getContainerName() {
        return this.containerName;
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

    public static final class Builder {
        private String accountKey; 
        private String accountName; 
        private java.util.Map<String, ?> advancedParameters; 
        private String compressionCodec; 
        private String containerName; 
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

        private Builder() {
        } 

        private Builder(AzureBlobIngestionConfigurationSource model) {
            this.accountKey = model.accountKey;
            this.accountName = model.accountName;
            this.advancedParameters = model.advancedParameters;
            this.compressionCodec = model.compressionCodec;
            this.containerName = model.containerName;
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
        } 

        /**
         * <p>The account key.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdGtleQ==</p>
         */
        public Builder accountKey(String accountKey) {
            this.accountKey = accountKey;
            return this;
        }

        /**
         * <p>The account name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test001</p>
         */
        public Builder accountName(String accountName) {
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>The advanced parameter settings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;: &quot;xxx&quot;}</p>
         */
        public Builder advancedParameters(java.util.Map<String, ?> advancedParameters) {
            this.advancedParameters = advancedParameters;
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
         * <p>The container name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-container</p>
         */
        public Builder containerName(String containerName) {
            this.containerName = containerName;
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
         * <p>The endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://your-storage.blob.core.windows.net">https://your-storage.blob.core.windows.net</a></p>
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
         * <p>The context browsing support.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder tagPackId(Boolean tagPackId) {
            this.tagPackId = tagPackId;
            return this;
        }

        /**
         * <p>The extracted time field.</p>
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
         * <p>The regex for extracting time.</p>
         * 
         * <strong>example:</strong>
         * <p>[0-9]{0,2}/[0-9a-zA-Z]+/[0-9:,]+</p>
         */
        public Builder timePattern(String timePattern) {
            this.timePattern = timePattern;
            return this;
        }

        /**
         * <p>The time field partition.</p>
         * 
         * <strong>example:</strong>
         * <p>GMT+08:00</p>
         */
        public Builder timeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }

        public AzureBlobIngestionConfigurationSource build() {
            return new AzureBlobIngestionConfigurationSource(this);
        } 

    } 

}
