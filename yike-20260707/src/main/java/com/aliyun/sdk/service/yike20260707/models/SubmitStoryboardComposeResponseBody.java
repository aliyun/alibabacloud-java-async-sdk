// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link SubmitStoryboardComposeResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitStoryboardComposeResponseBody</p>
 */
public class SubmitStoryboardComposeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SubmitStoryboardComposeResponseBody(Builder builder) {
        this.artifacts = builder.artifacts;
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitStoryboardComposeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifacts
     */
    public java.util.List<Artifacts> getArtifacts() {
        return this.artifacts;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Artifacts> artifacts; 
        private String jobId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SubmitStoryboardComposeResponseBody model) {
            this.artifacts = model.artifacts;
            this.jobId = model.jobId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of assets.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Status&quot;:&quot;generating&quot;,&quot;Type&quot;:&quot;video&quot;,&quot;Name&quot;:&quot;47_0b24835a7a474cb1ae59a654eb583b62&quot;}]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d89255015be749b0a449f6f72c07eef0</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>01A1A98A-6958-53F5-A59C-4DBA1A688952</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SubmitStoryboardComposeResponseBody build() {
            return new SubmitStoryboardComposeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitStoryboardComposeResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitStoryboardComposeResponseBody</p>
     */
    public static class Artifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Artifacts(Builder builder) {
            this.assetId = builder.assetId;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifacts create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String assetId; 
            private String name; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.assetId = model.assetId;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the asset, which is the media asset ID obtained after registration.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The name of the asset. The name of the same asset must remain consistent across calls.</p>
             * 
             * <strong>example:</strong>
             * <p>test_pre</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the asset. Valid values: generating, completed, and failed.</p>
             * 
             * <strong>example:</strong>
             * <p>generating</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The Asset Type. Valid values: image, audio, video, document, mainBody, and editing.</p>
             * 
             * <strong>example:</strong>
             * <p>editing</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
}
