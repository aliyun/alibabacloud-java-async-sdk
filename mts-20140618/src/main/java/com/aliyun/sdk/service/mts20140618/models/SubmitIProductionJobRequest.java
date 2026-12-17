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
 * {@link SubmitIProductionJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitIProductionJobRequest</p>
 */
public class SubmitIProductionJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FunctionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobParams")
    private String jobParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    private String modelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NotifyUrl")
    private String notifyUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Output")
    private String output;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PipelineId")
    private String pipelineId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduleParams")
    private String scheduleParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private SubmitIProductionJobRequest(Builder builder) {
        super(builder);
        this.functionName = builder.functionName;
        this.input = builder.input;
        this.jobParams = builder.jobParams;
        this.modelId = builder.modelId;
        this.notifyUrl = builder.notifyUrl;
        this.output = builder.output;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.pipelineId = builder.pipelineId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.scheduleParams = builder.scheduleParams;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitIProductionJobRequest create() {
        return builder().build();
    }

@Override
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
     * @return jobParams
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * @return modelId
     */
    public String getModelId() {
        return this.modelId;
    }

    /**
     * @return notifyUrl
     */
    public String getNotifyUrl() {
        return this.notifyUrl;
    }

    /**
     * @return output
     */
    public String getOutput() {
        return this.output;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return pipelineId
     */
    public String getPipelineId() {
        return this.pipelineId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return scheduleParams
     */
    public String getScheduleParams() {
        return this.scheduleParams;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitIProductionJobRequest, Builder> {
        private String functionName; 
        private String input; 
        private String jobParams; 
        private String modelId; 
        private String notifyUrl; 
        private String output; 
        private String ownerAccount; 
        private Long ownerId; 
        private String pipelineId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String scheduleParams; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitIProductionJobRequest request) {
            super(request);
            this.functionName = request.functionName;
            this.input = request.input;
            this.jobParams = request.jobParams;
            this.modelId = request.modelId;
            this.notifyUrl = request.notifyUrl;
            this.output = request.output;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.pipelineId = request.pipelineId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.scheduleParams = request.scheduleParams;
            this.userData = request.userData;
        } 

        /**
         * <p>The name of the algorithm. For the regions supported by each algorithm, see <a href="https://help.aliyun.com/document_detail/43248.html">Regions</a>. Valid values:</p>
         * <ul>
         * <li><p><strong>VideoH2V</strong>: intelligent landscape-to-portrait for video</p>
         * </li>
         * <li><p><strong>VideoDelogo</strong>: video logo removal</p>
         * </li>
         * <li><p><strong>Cover</strong>: intelligent cover</p>
         * </li>
         * <li><p><strong>VideoClip</strong>: video synopsis</p>
         * </li>
         * <li><p><strong>ImageH2V</strong>: intelligent landscape-to-portrait for image</p>
         * </li>
         * <li><p><strong>ImageDelogo</strong>: image logo removal</p>
         * </li>
         * <li><p><strong>CaptionExtraction</strong>: caption extraction (the algorithm takes the URL of the video to be processed as input and outputs the extracted caption file)</p>
         * </li>
         * <li><p><strong>VideoDetext</strong>: video caption removal</p>
         * </li>
         * <li><p><strong>VideoGreenScreenMatting</strong>: image matting (the algorithm takes the URL of the video to be matted and the URL of the replacement background image as input, and outputs the composited video)</p>
         * </li>
         * <li><p><strong>MusicSegmentDetect</strong>: chorus detection (takes the URL of the audio or video to be processed as input, and outputs the start and end times of each detected chorus segment. If no chorus is detected, an empty result is returned)</p>
         * </li>
         * <li><p><strong>AudioMixing</strong>: audio mixing</p>
         * </li>
         * <li><p><strong>AudioBeatDetection</strong>: beat detection (takes the URL of the audio or video to be processed as input, and outputs the detected beat time list BeatList and downbeat time list DownBeatList)</p>
         * </li>
         * <li><p><strong>ImageCartoonize</strong>: 3D style and face stylization (to use the face stylization feature, contact the DingTalk account yuanzhigao1209)</p>
         * </li>
         * <li><p><strong>AudioQualityAssessment</strong>: audio quality assessment</p>
         * </li>
         * <li><p><strong>FaceBeauty</strong>: video face beautification</p>
         * </li>
         * <li><p><strong>SpeechDenoise</strong>: intelligent noise reduction</p>
         * <blockquote>
         * <p>Audio quality assessment supports 16-bit quantized WAV audio files, mono or stereo channels, and sampling rates ranging from 8000 to 48000 Hz.</p>
         * </blockquote>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ImageCartoonize</p>
         */
        public Builder functionName(String functionName) {
            this.putQueryParameter("FunctionName", functionName);
            this.functionName = functionName;
            return this;
        }

        /**
         * <p>The OSS Bucket of the input file. Currently, only OSS paths are supported, and the region of the OSS bucket must be the same as the region of the current MPS service. You can obtain the path from the <strong>MPS console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong> or by selecting the corresponding bucket in the OSS console.</p>
         * <blockquote>
         * <p>Depending on the algorithm, Input may be required in certain scenarios. Specify this parameter based on your business requirements.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oss://example-****.oss-cn-shanghai.aliyuncs.com/example.mp4</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The algorithm job parameters. This is a JSON object, and the content varies depending on the algorithm. For more information, see <a href="https://help.aliyun.com/document_detail/352026.html">Supplementary description of intelligent production operation parameters</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Model&quot;:&quot;gif&quot;}</p>
         */
        public Builder jobParams(String jobParams) {
            this.putQueryParameter("JobParams", jobParams);
            this.jobParams = jobParams;
            return this;
        }

        /**
         * <p>The algorithm model ID. If this parameter is left empty, the default model for the corresponding algorithm is used. In most cases, leave this parameter empty to use the default model.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder modelId(String modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The callback URL. Currently, only MNS MSMQ are supported. You can view the MSMQ path in the <strong>MNS console</strong> &gt; <strong>Queue List</strong> &gt; <strong>Details</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>mns://125340688170****.mns.cn-beijing.aliyuncs.com/queues/example-pipeline</p>
         */
        public Builder notifyUrl(String notifyUrl) {
            this.putQueryParameter("NotifyUrl", notifyUrl);
            this.notifyUrl = notifyUrl;
            return this;
        }

        /**
         * <p>The OSS Bucket of the output file. Currently, only OSS paths are supported. You can obtain the path from the <strong>MPS console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong> or by selecting the corresponding bucket in the OSS console. The region of the OSS bucket must be the same as the region of the current MPS service.</p>
         * <blockquote>
         * <p>The format is <code>oss://example-****.oss-cn-shanghai.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</code>, where <code>{source}</code>, <code>{timestamp}</code>, and <code>{sequenceId}</code> are placeholders that are populated with the input file name, UNIX timestamp, and sequence number, respectively. The placeholders are not mandatory. However, for algorithms that produce multiple outputs, such as intelligent cover, include the sequence number placeholder to ensure unique output file paths. The file extension is user-defined.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>oss://example-****.oss-cn-shanghai.aliyuncs.com/iproduction/{source}-{timestamp}-{sequenceId}.srt</p>
         */
        public Builder output(String output) {
            this.putQueryParameter("Output", output);
            this.output = output;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The ID of the MPS queue. You can obtain the ID from the <strong>MPS console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queue</strong>. This parameter is used to determine the job callback queue and provide tenant isolation. If this parameter is not specified, the default MPS queue is used, which supports a maximum of 10 concurrent jobs and is not bound to message notifications.</p>
         * 
         * <strong>example:</strong>
         * <p>39f8e0bc005e4f309379701645f4****</p>
         */
        public Builder pipelineId(String pipelineId) {
            this.putQueryParameter("PipelineId", pipelineId);
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The job scheduling parameters for configuring task scheduling. This parameter is optional. Leave it empty if not needed.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder scheduleParams(String scheduleParams) {
            this.putQueryParameter("ScheduleParams", scheduleParams);
            this.scheduleParams = scheduleParams;
            return this;
        }

        /**
         * <p>The custom business data that is returned in the callback message to the callback URL. This parameter is optional. Leave it empty if not needed.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;value&quot;}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public SubmitIProductionJobRequest build() {
            return new SubmitIProductionJobRequest(this);
        } 

    } 

}
