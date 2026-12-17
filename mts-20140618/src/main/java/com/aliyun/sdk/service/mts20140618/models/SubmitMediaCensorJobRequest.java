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
 * {@link SubmitMediaCensorJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitMediaCensorJobRequest</p>
 */
public class SubmitMediaCensorJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Barrages")
    private String barrages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CoverImages")
    private String coverImages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExternalUrl")
    private String externalUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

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
    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VideoCensorConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private String videoCensorConfig;

    private SubmitMediaCensorJobRequest(Builder builder) {
        super(builder);
        this.barrages = builder.barrages;
        this.coverImages = builder.coverImages;
        this.description = builder.description;
        this.externalUrl = builder.externalUrl;
        this.input = builder.input;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.pipelineId = builder.pipelineId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.title = builder.title;
        this.userData = builder.userData;
        this.videoCensorConfig = builder.videoCensorConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitMediaCensorJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return barrages
     */
    public String getBarrages() {
        return this.barrages;
    }

    /**
     * @return coverImages
     */
    public String getCoverImages() {
        return this.coverImages;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return externalUrl
     */
    public String getExternalUrl() {
        return this.externalUrl;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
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
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    /**
     * @return videoCensorConfig
     */
    public String getVideoCensorConfig() {
        return this.videoCensorConfig;
    }

    public static final class Builder extends Request.Builder<SubmitMediaCensorJobRequest, Builder> {
        private String barrages; 
        private String coverImages; 
        private String description; 
        private String externalUrl; 
        private String input; 
        private String ownerAccount; 
        private Long ownerId; 
        private String pipelineId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String title; 
        private String userData; 
        private String videoCensorConfig; 

        private Builder() {
            super();
        } 

        private Builder(SubmitMediaCensorJobRequest request) {
            super(request);
            this.barrages = request.barrages;
            this.coverImages = request.coverImages;
            this.description = request.description;
            this.externalUrl = request.externalUrl;
            this.input = request.input;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.pipelineId = request.pipelineId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.title = request.title;
            this.userData = request.userData;
            this.videoCensorConfig = request.videoCensorConfig;
        } 

        /**
         * <p>The string.</p>
         * 
         * <strong>example:</strong>
         * <p>hello world</p>
         */
        public Builder barrages(String barrages) {
            this.putQueryParameter("Barrages", barrages);
            this.barrages = barrages;
            return this;
        }

        /**
         * <p>The OSS files of cover images. You can obtain the files from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>. A maximum of five cover images are supported. This is a JSON array.</p>
         * <ul>
         * <li><p>Bucket: The name of the OSS bucket for the input file.</p>
         * </li>
         * <li><p>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</p>
         * </li>
         * <li><p>Object: The OSS object to be moderated.</p>
         * <blockquote>
         * <p>The Object value cannot start with a forward slash (/). Otherwise, the API call fails.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Bucket&quot;:&quot;example-bucket-<strong><strong>&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example-</strong></strong>.jpeg&quot;}]</p>
         */
        public Builder coverImages(String coverImages) {
            this.putQueryParameter("CoverImages", coverImages);
            this.coverImages = coverImages;
            return this;
        }

        /**
         * <p>The video description. The maximum length is 128 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>example description</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The URL of the video.</p>
         */
        public Builder externalUrl(String externalUrl) {
            this.putQueryParameter("ExternalUrl", externalUrl);
            this.externalUrl = externalUrl;
            return this;
        }

        /**
         * <p>The OSS address of the media file to be moderated. Video files and audio files are supported. You can obtain the address from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>. To moderate image files, use the <code>CoverImage</code> parameter. This is a JSON object. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Input</a>.</p>
         * <ul>
         * <li><p>Bucket: The name of the OSS bucket for the input file.</p>
         * </li>
         * <li><p>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</p>
         * </li>
         * <li><p>Object: The OSS object to be moderated.</p>
         * <blockquote>
         * <p>The Object value cannot start with a forward slash (/). Otherwise, the API call fails.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Bucket&quot;:&quot;example-bucket-<strong><strong>&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example-</strong></strong>.flv&quot;}</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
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
         * <p>The MPS queue ID, which is used to bindmessage notifications. You can obtain the ID from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queue</strong>. If you leave this parameter empty, the default MPS queue is used to run the task. The default MPS queue supports a concurrency of 10. To increase the concurrency, &lt;props=&quot;china&quot;&gt;<a href="https://selfservice.console.aliyun.com/ticket/category/mts/recommend/1186">submit a ticket</a>&lt;props=&quot;intl&quot;&gt;<a href="https://workorder-intl.console.aliyun.com/?spm=5176.12246746.top-nav.ditem-sub.35da7bbcitpQnr#/ticket/createIndex">submit a ticket</a>.</p>
         * <blockquote>
         * <p>MPS queues can be created only in the backend. For related query and update operations, see <a href="https://help.aliyun.com/document_detail/188374.html">UpdatePipeline</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>b22c173cced04565b1f38f1ecc39****</p>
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
         * <p>The video title. The maximum length is 64 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello World</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>The custom user data. The maximum length is 128 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>UserDatatestid-001-****</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        /**
         * <p>The video moderation configuration and the OSS address for output snapshots. You can obtain the address from <strong>ApsaraVideo Media Processing console</strong> &gt; <strong>Media Management</strong> &gt; <strong>Media Library</strong>.</p>
         * <p>JSON object.</p>
         * <ul>
         * <li><p>OutputFile:</p>
         * <ul>
         * <li>Bucket: The name of the OSS bucket for the output file.</li>
         * <li>Location: The OSS region, which must be the same as the region of the ApsaraVideo Media Processing service.</li>
         * <li>Object: The OSS object to be moderated. {Count} is the placeholder for the sequence number of captured frames.</li>
         * </ul>
         * <p> The detailed moderation results are saved in the same folder as OutputFile, named {jobId}.output. For the specific field format of the output file, see <a href="https://help.aliyun.com/document_detail/609186.html">Content moderation result file fields</a>.</p>
         * </li>
         * <li><p>StoreVideoTimeline: Specifies whether to output a <code>{jobId}.video_timeline</code> file and store it in OSS. Set the value to true to output the file or false to skip the output. If you leave this parameter empty, the file is not output by default. For the file format, see <a href="https://help.aliyun.com/document_detail/91779.html">QueryMediaCensorJobDetail (videoTimeline example)</a>.</p>
         * </li>
         * <li><p>SaveType: The output mode. Set the value to abnormal to output only problematic frames, or all to output all frames.</p>
         * </li>
         * <li><p>Biztype: The moderation template. The default template is common. If you leave this parameter empty, common is used by default. To customize a moderation template, submit a ticket and then enter the user UID in this field.</p>
         * </li>
         * <li><p>Scene: The detection scenario. You can select detection scenarios. If you leave this parameter empty, terrorism and pornography detection are used by default. Available scenarios:</p>
         * <ul>
         * <li><p>porn: Pornography detection</p>
         * </li>
         * <li><p>terrorism: Terrorism detection</p>
         * </li>
         * <li><p>ad: Image and text violation detection</p>
         * </li>
         * <li><p>live: Undesirable scene detection</p>
         * </li>
         * <li><p>logo: Logo detection</p>
         * </li>
         * <li><p>audio: Audio anti-spam detection</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <blockquote>
         * <p>For input files with audio tracks, the audio scenario performs audio moderation. Do not specify audio for input files without audio tracks.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Scenes&quot; : [&quot;porn&quot;], &quot;OutputFile&quot;:{&quot;Bucket&quot;: &quot;example-001&quot;,&quot;Location&quot;: &quot;oss-cn-hangzhou&quot;,&quot;Object&quot;: &quot;test/example-{Count}.jpg&quot;},&quot;SaveType&quot; : &quot;abnormal&quot;,&quot;BizType&quot;:&quot;common&quot;}</p>
         */
        public Builder videoCensorConfig(String videoCensorConfig) {
            this.putQueryParameter("VideoCensorConfig", videoCensorConfig);
            this.videoCensorConfig = videoCensorConfig;
            return this;
        }

        @Override
        public SubmitMediaCensorJobRequest build() {
            return new SubmitMediaCensorJobRequest(this);
        } 

    } 

}
