// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link QueryIProductionJobResponseBody} extends {@link TeaModel}
 *
 * <p>QueryIProductionJobResponseBody</p>
 */
public class QueryIProductionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FunctionName")
    private String functionName;

    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("JobParams")
    private String jobParams;

    @com.aliyun.core.annotation.NameInMap("Output")
    private String output;

    @com.aliyun.core.annotation.NameInMap("PipelineId")
    private String pipelineId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private String result;

    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private QueryIProductionJobResponseBody(Builder builder) {
        this.functionName = builder.functionName;
        this.input = builder.input;
        this.jobId = builder.jobId;
        this.jobParams = builder.jobParams;
        this.output = builder.output;
        this.pipelineId = builder.pipelineId;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.state = builder.state;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryIProductionJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return functionName
     */
    public String getFunctionName() {
        return this.functionName;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return jobParams
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * @return output
     */
    public String getOutput() {
        return this.output;
    }

    /**
     * @return pipelineId
     */
    public String getPipelineId() {
        return this.pipelineId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return result
     */
    public String getResult() {
        return this.result;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder {
        private String functionName; 
        private String input; 
        private String jobId; 
        private String jobParams; 
        private String output; 
        private String pipelineId; 
        private String requestId; 
        private String result; 
        private String state; 
        private String userData; 

        private Builder() {
        } 

        private Builder(QueryIProductionJobResponseBody model) {
            this.functionName = model.functionName;
            this.input = model.input;
            this.jobId = model.jobId;
            this.jobParams = model.jobParams;
            this.output = model.output;
            this.pipelineId = model.pipelineId;
            this.requestId = model.requestId;
            this.result = model.result;
            this.state = model.state;
            this.userData = model.userData;
        } 

        /**
         * <p>The algorithm name. Valid values:</p>
         * <ul>
         * <li><p><strong>VideoH2V</strong>: intelligent landscape-to-portrait.</p>
         * </li>
         * <li><p><strong>VideoDelogo</strong>: video logo removal.</p>
         * </li>
         * <li><p><strong>Cover</strong>: intelligent cover.</p>
         * </li>
         * <li><p><strong>VideoClip</strong>: video synopsis.</p>
         * </li>
         * <li><p><strong>ImageH2V</strong>: landscape-to-portrait.</p>
         * </li>
         * <li><p><strong>ImageDelogo</strong>: image logo removal.</p>
         * </li>
         * <li><p><strong>CaptionExtraction</strong>: caption extraction.</p>
         * </li>
         * <li><p><strong>VideoDetext</strong>: video caption removal.</p>
         * </li>
         * <li><p><strong>VideoGreenScreenMatting</strong>: image matting.</p>
         * </li>
         * <li><p><strong>MusicSegmentDetect</strong>: chorus detection.</p>
         * </li>
         * <li><p><strong>AudioMixing</strong>: audio mixing.</p>
         * </li>
         * <li><p><strong>AudioBeatDetection</strong>: beat detection.</p>
         * </li>
         * <li><p><strong>ImageCartoonize</strong>: 3D style and face stylization. To use the face stylization feature, contact the DingTalk account yuanzhigao1209.</p>
         * </li>
         * <li><p><strong>AudioQualityAssessment</strong>: audio quality assessment.</p>
         * <blockquote>
         * <p>Audio quality assessment supports 16-bit quantized WAV audio files with mono or stereo channels and a sampling rate range of 8000 to 48000 Hz.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ImageCartoonize</p>
         */
        public Builder functionName(String functionName) {
            this.functionName = functionName;
            return this;
        }

        /**
         * <p>The OSS bucket of the input file.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-****.oss-cn-hangzhou.aliyuncs.com/example.mp4</p>
         */
        public Builder input(String input) {
            this.input = input;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>88c6ca184c0e432bbf5b665e2a15****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The algorithm job parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{mode:&quot;gif&quot;}</p>
         */
        public Builder jobParams(String jobParams) {
            this.jobParams = jobParams;
            return this;
        }

        /**
         * <p>The OSS bucket of the output file.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-****.oss-cn-hangzhou.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</p>
         */
        public Builder output(String output) {
            this.output = output;
            return this;
        }

        /**
         * <p>The MPS queue ID.</p>
         * 
         * <strong>example:</strong>
         * <p>39f8e0bc005e4f309379701645f4****</p>
         */
        public Builder pipelineId(String pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D127C68E-F1A1-4CE5-A874-8FF724881A12</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The detailed information about the job result. For more information, see <a href="https://help.aliyun.com/document_detail/352026.html">Supplementary description of intelligent production operation parameters</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Code&quot;:&quot;Success&quot;,&quot;Data&quot;:&quot;{&quot;result&quot;:[{&quot;file&quot;:&quot;iproduction/test-result.jpg&quot;},{&quot;file&quot;:&quot;iproduction/test-origin.jpg&quot;}]}&quot;,&quot;Message&quot;:&quot;Successful.&quot;}</p>
         */
        public Builder result(String result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The job status. Valid values:</p>
         * <ul>
         * <li><p>Queuing: The job is queued.</p>
         * </li>
         * <li><p>Analysing: The job is being analyzed.</p>
         * </li>
         * <li><p>Fail: The job failed.</p>
         * </li>
         * <li><p>Success: The job succeeded.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        /**
         * <p>The user business data.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder userData(String userData) {
            this.userData = userData;
            return this;
        }

        public QueryIProductionJobResponseBody build() {
            return new QueryIProductionJobResponseBody(this);
        } 

    } 

}
