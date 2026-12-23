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
 * {@link RunPipelineRequest} extends {@link RequestModel}
 *
 * <p>RunPipelineRequest</p>
 */
public class RunPipelineRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("pipelineName")
    private String pipelineName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("backfill")
    private Backfill backfill;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fromTime")
    private Long fromTime;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("output")
    private Output output;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("toTime")
    private Long toTime;

    private RunPipelineRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.pipelineName = builder.pipelineName;
        this.backfill = builder.backfill;
        this.fromTime = builder.fromTime;
        this.output = builder.output;
        this.toTime = builder.toTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunPipelineRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return pipelineName
     */
    public String getPipelineName() {
        return this.pipelineName;
    }

    /**
     * @return backfill
     */
    public Backfill getBackfill() {
        return this.backfill;
    }

    /**
     * @return fromTime
     */
    public Long getFromTime() {
        return this.fromTime;
    }

    /**
     * @return output
     */
    public Output getOutput() {
        return this.output;
    }

    /**
     * @return toTime
     */
    public Long getToTime() {
        return this.toTime;
    }

    public static final class Builder extends Request.Builder<RunPipelineRequest, Builder> {
        private String agentSpace; 
        private String pipelineName; 
        private Backfill backfill; 
        private Long fromTime; 
        private Output output; 
        private Long toTime; 

        private Builder() {
            super();
        } 

        private Builder(RunPipelineRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.pipelineName = request.pipelineName;
            this.backfill = request.backfill;
            this.fromTime = request.fromTime;
            this.output = request.output;
            this.toTime = request.toTime;
        } 

        /**
         * <p>The name of the AgentSpace where the pipeline is located.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The name of the pipeline to trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        public Builder pipelineName(String pipelineName) {
            this.putPathParameter("pipelineName", pipelineName);
            this.pipelineName = pipelineName;
            return this;
        }

        /**
         * <p>The backfill configuration. If provided, you must specify a start time and an end time, with a maximum span of 30 days. If omitted, the standard run semantics apply.</p>
         */
        public Builder backfill(Backfill backfill) {
            this.putBodyParameter("backfill", backfill);
            this.backfill = backfill;
            return this;
        }

        /**
         * <p>The start time of the data processing window in UNIX seconds. This parameter is required for SQL pipelines and time window-based WorkItem sources. It can be omitted for checkpoint-based WorkItem sources such as Dataset and Logstore Pull.</p>
         * 
         * <strong>example:</strong>
         * <p>1735660800</p>
         */
        public Builder fromTime(Long fromTime) {
            this.putBodyParameter("fromTime", fromTime);
            this.fromTime = fromTime;
            return this;
        }

        /**
         * <p>The output control settings. SQL pipelines support overriding these settings. WorkItem pipelines use the saved sink configurations and must keep the default values.</p>
         */
        public Builder output(Output output) {
            this.putBodyParameter("output", output);
            this.output = output;
            return this;
        }

        /**
         * <p>The end time of the data processing window in UNIX seconds. This parameter must be provided together with fromTime and must be greater than fromTime when a time window is applicable. It can be omitted for checkpoint-based WorkItem sources.</p>
         * 
         * <strong>example:</strong>
         * <p>1735747200</p>
         */
        public Builder toTime(Long toTime) {
            this.putBodyParameter("toTime", toTime);
            this.toTime = toTime;
            return this;
        }

        @Override
        public RunPipelineRequest build() {
            return new RunPipelineRequest(this);
        } 

    } 

    /**
     * 
     * {@link RunPipelineRequest} extends {@link TeaModel}
     *
     * <p>RunPipelineRequest</p>
     */
    public static class Backfill extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("backfillId")
        private String backfillId;

        @com.aliyun.core.annotation.NameInMap("clientToken")
        private String clientToken;

        @com.aliyun.core.annotation.NameInMap("expectedVersion")
        private Integer expectedVersion;

        @com.aliyun.core.annotation.NameInMap("keyColumns")
        private java.util.List<String> keyColumns;

        @com.aliyun.core.annotation.NameInMap("onConflict")
        private String onConflict;

        private Backfill(Builder builder) {
            this.backfillId = builder.backfillId;
            this.clientToken = builder.clientToken;
            this.expectedVersion = builder.expectedVersion;
            this.keyColumns = builder.keyColumns;
            this.onConflict = builder.onConflict;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Backfill create() {
            return builder().build();
        }

        /**
         * @return backfillId
         */
        public String getBackfillId() {
            return this.backfillId;
        }

        /**
         * @return clientToken
         */
        public String getClientToken() {
            return this.clientToken;
        }

        /**
         * @return expectedVersion
         */
        public Integer getExpectedVersion() {
            return this.expectedVersion;
        }

        /**
         * @return keyColumns
         */
        public java.util.List<String> getKeyColumns() {
            return this.keyColumns;
        }

        /**
         * @return onConflict
         */
        public String getOnConflict() {
            return this.onConflict;
        }

        public static final class Builder {
            private String backfillId; 
            private String clientToken; 
            private Integer expectedVersion; 
            private java.util.List<String> keyColumns; 
            private String onConflict; 

            private Builder() {
            } 

            private Builder(Backfill model) {
                this.backfillId = model.backfillId;
                this.clientToken = model.clientToken;
                this.expectedVersion = model.expectedVersion;
                this.keyColumns = model.keyColumns;
                this.onConflict = model.onConflict;
            } 

            /**
             * <p>The UUID v4 for this confirmation, shared across all windows.</p>
             * 
             * <strong>example:</strong>
             * <p>e806cf4b-3548-45cc-9404-0f1567aa2147</p>
             */
            public Builder backfillId(String backfillId) {
                this.backfillId = backfillId;
                return this;
            }

            /**
             * <p>The UUID v4 for single-window submission, which remains unchanged during network retries.</p>
             * 
             * <strong>example:</strong>
             * <p>239ec39b-ed3a-42ba-b41a-56034edc82d6</p>
             */
            public Builder clientToken(String clientToken) {
                this.clientToken = clientToken;
                return this;
            }

            /**
             * <p>The saved pipeline version confirmed by the user.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder expectedVersion(Integer expectedVersion) {
                this.expectedVersion = expectedVersion;
                return this;
            }

            /**
             * <p>The business key columns used to match the original table. You must select at least one column. Records are considered identical only if the values of all selected columns are the same.</p>
             */
            public Builder keyColumns(java.util.List<String> keyColumns) {
                this.keyColumns = keyColumns;
                return this;
            }

            /**
             * <p>The conflict resolution policy for business keys. Valid values:</p>
             * <ul>
             * <li>SkipExisting: Skips existing records.</li>
             * <li>UpdateExisting: Updates only the changed writable columns when the business key uniquely matches.
             * Both policies insert missing records. Default value: SkipExisting. When overwriting, you must retain at least one updatable non-business key field.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SkipExisting</p>
             */
            public Builder onConflict(String onConflict) {
                this.onConflict = onConflict;
                return this;
            }

            public Backfill build() {
                return new Backfill(this);
            } 

        } 

    }
    /**
     * 
     * {@link RunPipelineRequest} extends {@link TeaModel}
     *
     * <p>RunPipelineRequest</p>
     */
    public static class Output extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataset")
        private Boolean dataset;

        @com.aliyun.core.annotation.NameInMap("inline")
        private Boolean inline;

        private Output(Builder builder) {
            this.dataset = builder.dataset;
            this.inline = builder.inline;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Output create() {
            return builder().build();
        }

        /**
         * @return dataset
         */
        public Boolean getDataset() {
            return this.dataset;
        }

        /**
         * @return inline
         */
        public Boolean getInline() {
            return this.inline;
        }

        public static final class Builder {
            private Boolean dataset; 
            private Boolean inline; 

            private Builder() {
            } 

            private Builder(Output model) {
                this.dataset = model.dataset;
                this.inline = model.inline;
            } 

            /**
             * <p>Specifies whether to write data to the destination dataset. Default value: true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder dataset(Boolean dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>Specifies whether to return inline results in the response. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder inline(Boolean inline) {
                this.inline = inline;
                return this;
            }

            public Output build() {
                return new Output(this);
            } 

        } 

    }
}
