// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link PipelineOssSource} extends {@link TeaModel}
 *
 * <p>PipelineOssSource</p>
 */
public class PipelineOssSource extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("format")
    private String format;

    @com.aliyun.core.annotation.NameInMap("formatOptions")
    private java.util.Map<String, ?> formatOptions;

    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.NameInMap("roleArn")
    private String roleArn;

    @com.aliyun.core.annotation.NameInMap("uri")
    private String uri;

    private PipelineOssSource(Builder builder) {
        this.format = builder.format;
        this.formatOptions = builder.formatOptions;
        this.region = builder.region;
        this.roleArn = builder.roleArn;
        this.uri = builder.uri;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PipelineOssSource create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return format
     */
    public String getFormat() {
        return this.format;
    }

    /**
     * @return formatOptions
     */
    public java.util.Map<String, ?> getFormatOptions() {
        return this.formatOptions;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return uri
     */
    public String getUri() {
        return this.uri;
    }

    public static final class Builder {
        private String format; 
        private java.util.Map<String, ?> formatOptions; 
        private String region; 
        private String roleArn; 
        private String uri; 

        private Builder() {
        } 

        private Builder(PipelineOssSource model) {
            this.format = model.format;
            this.formatOptions = model.formatOptions;
            this.region = model.region;
            this.roleArn = model.roleArn;
            this.uri = model.uri;
        } 

        /**
         * <p>The OSS data format. <code>media</code> represents audio and video, and <code>mcap</code> represents MCAP. Each file generates one record. <code>lerobot</code> represents LeRobot. Each episode generates one record. The server identifies v2.1 or v3.0 based on <code>codebase_version</code> in <code>meta/info.json</code> and supports mixed import of both versions.</p>
         * 
         * <strong>example:</strong>
         * <p>lerobot</p>
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * <p>Optional. All formats currently use the default import rules. Omit <code>formatOptions</code> or pass an empty object <code>{}</code>. Passing a non-empty object or other JSON type returns a parameter error. Query pipelines omit empty configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder formatOptions(java.util.Map<String, ?> formatOptions) {
            this.formatOptions = formatOptions;
            return this;
        }

        /**
         * <p>The region where the OSS bucket resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * <p>The ARN of the RAM role used to access OSS. The role must belong to the current authenticated account and have the required OSS access permissions for the target data.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/oss-reader</p>
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The OSS address in the format <code>oss://&lt;bucket&gt;/&lt;path&gt;</code>.</p>
         * <ul>
         * <li><code>media</code> and <code>mcap</code> support a single file or a directory ending with <code>/</code>. Directories match only files at the current level and do not recursively scan subdirectories. Audio and video addresses must not contain <code>?</code> or <code>#</code>. File extensions are case-insensitive. MCAP file names must end with lowercase <code>.mcap</code>.</li>
         * <li><code>lerobot</code> supports a single dataset package directory or a parent directory. When a parent directory is specified, only dataset packages in its immediate subdirectories are checked.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/robot-datasets/example/</p>
         */
        public Builder uri(String uri) {
            this.uri = uri;
            return this;
        }

        public PipelineOssSource build() {
            return new PipelineOssSource(this);
        } 

    } 

}
