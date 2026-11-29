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
         * <p>The OSS data format. LeRobot identifies the data version from meta/info.json and supports v2.1 in the initial release. MCAP imports exact objects or directories.</p>
         * 
         * <strong>example:</strong>
         * <p>lerobot</p>
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * <p>Optional. If omitted or set to {}, the default configurations are used.</p>
         * <p>The following example shows the structure of mcap_mapping, where the key is the camera view and the value is the MCAP topic path.</p>
         * <pre><code class="language-json">{
         *   &quot;formatOptions&quot;: {
         *     &quot;mcap_mapping&quot;: {
         *       &quot;video_camera_right&quot;: &quot;/example/camera/right&quot;,
         *       &quot;video_camera_left&quot;: &quot;/example/camera/left&quot;,
         *       &quot;video_camera_head&quot;: &quot;/example/camera/head&quot;
         *     }
         *   }
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder formatOptions(java.util.Map<String, ?> formatOptions) {
            this.formatOptions = formatOptions;
            return this;
        }

        /**
         * <p>The region where the OSS bucket is located.</p>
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
         * <p>The OSS URI in the format of oss://<bucket>/<path>. LeRobot accepts package directories or parent directories, and the batch scope includes direct candidate packages in the first batch of OSS list results. MCAP accepts exact object keys ending with .mcap or directories ending with /, where directories match only direct .mcap objects.</p>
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
