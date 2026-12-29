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
 * {@link GetMontageJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetMontageJobResponseBody</p>
 */
public class GetMontageJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MontageJob")
    private MontageJob montageJob;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetMontageJobResponseBody(Builder builder) {
        this.montageJob = builder.montageJob;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMontageJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return montageJob
     */
    public MontageJob getMontageJob() {
        return this.montageJob;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private MontageJob montageJob; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetMontageJobResponseBody model) {
            this.montageJob = model.montageJob;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The intelligent video montage task information.</p>
         */
        public Builder montageJob(MontageJob montageJob) {
            this.montageJob = montageJob;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>07F3****BD42</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetMontageJobResponseBody build() {
            return new GetMontageJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMontageJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetMontageJobResponseBody</p>
     */
    public static class MontageJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private String projectId;

        @com.aliyun.core.annotation.NameInMap("ResultUrls")
        private String resultUrls;

        @com.aliyun.core.annotation.NameInMap("Stage")
        private String stage;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Timelines")
        private String timelines;

        private MontageJob(Builder builder) {
            this.jobId = builder.jobId;
            this.projectId = builder.projectId;
            this.resultUrls = builder.resultUrls;
            this.stage = builder.stage;
            this.status = builder.status;
            this.timelines = builder.timelines;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MontageJob create() {
            return builder().build();
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return projectId
         */
        public String getProjectId() {
            return this.projectId;
        }

        /**
         * @return resultUrls
         */
        public String getResultUrls() {
            return this.resultUrls;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return timelines
         */
        public String getTimelines() {
            return this.timelines;
        }

        public static final class Builder {
            private String jobId; 
            private String projectId; 
            private String resultUrls; 
            private String stage; 
            private String status; 
            private String timelines; 

            private Builder() {
            } 

            private Builder(MontageJob model) {
                this.jobId = model.jobId;
                this.projectId = model.projectId;
                this.resultUrls = model.resultUrls;
                this.stage = model.stage;
                this.status = model.status;
                this.timelines = model.timelines;
            } 

            /**
             * <p>The ID of the parent montage task.</p>
             * 
             * <strong>example:</strong>
             * <p>montage_7a91****b5c6</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The ID of the editing project.</p>
             * 
             * <strong>example:</strong>
             * <p>6f2d****42aa</p>
             */
            public Builder projectId(String projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The list of final videos. The value is a JSON array string that contains fields such as Url, MediaId, and Duration. The duration is measured in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;MediaId&quot;:&quot;92e2****23d2&quot;,&quot;Url&quot;:&quot;<a href="https://example.com/montage/output.mp4%22,%22Duration%22:30%7D%5D">https://example.com/montage/output.mp4&quot;,&quot;Duration&quot;:30}]</a></p>
             */
            public Builder resultUrls(String resultUrls) {
                this.resultUrls = resultUrls;
                return this;
            }

            /**
             * <p>The current stage of the task. Valid values: ShotsScript, MaterialSupplement, EditAssemble, and Completed.</p>
             * 
             * <strong>example:</strong>
             * <p>Completed</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>The status of the task. Valid values: Queued, Running, Succeeded, and Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Succeeded</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of timelines returned when only timelines are output. The value is a JSON array string that contains fields such as TimelineId and DownloadURL.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;TimelineId&quot;:&quot;92c5****20ab&quot;,&quot;DownloadURL&quot;:&quot;<a href="https://example.com/montage/timeline.json%22%7D%5D">https://example.com/montage/timeline.json&quot;}]</a></p>
             */
            public Builder timelines(String timelines) {
                this.timelines = timelines;
                return this;
            }

            public MontageJob build() {
                return new MontageJob(this);
            } 

        } 

    }
}
