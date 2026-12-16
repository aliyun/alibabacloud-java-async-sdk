// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CreateCrossCloudExportPipelineRunResponseBody} extends {@link TeaModel}
 *
 * <p>CreateCrossCloudExportPipelineRunResponseBody</p>
 */
public class CreateCrossCloudExportPipelineRunResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private CreateCrossCloudExportPipelineRunResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCrossCloudExportPipelineRunResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(CreateCrossCloudExportPipelineRunResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business response.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public CreateCrossCloudExportPipelineRunResponseBody build() {
            return new CreateCrossCloudExportPipelineRunResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateCrossCloudExportPipelineRunResponseBody} extends {@link TeaModel}
     *
     * <p>CreateCrossCloudExportPipelineRunResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExportPipelineRunId")
        private String exportPipelineRunId;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        private Data(Builder builder) {
            this.exportPipelineRunId = builder.exportPipelineRunId;
            this.requestId = builder.requestId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return exportPipelineRunId
         */
        public String getExportPipelineRunId() {
            return this.exportPipelineRunId;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        public static final class Builder {
            private String exportPipelineRunId; 
            private String requestId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.exportPipelineRunId = model.exportPipelineRunId;
                this.requestId = model.requestId;
            } 

            /**
             * <p>The ID of the export pipeline run in the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
             */
            public Builder exportPipelineRunId(String exportPipelineRunId) {
                this.exportPipelineRunId = exportPipelineRunId;
                return this;
            }

            /**
             * <p>The request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>req-cross-cloud</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
