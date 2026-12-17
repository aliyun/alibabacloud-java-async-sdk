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
 * {@link AddSmarttagTemplateRequest} extends {@link RequestModel}
 *
 * <p>AddSmarttagTemplateRequest</p>
 */
public class AddSmarttagTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyseTypes")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analyseTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FaceCategoryIds")
    private String faceCategoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FaceCustomParamsConfig")
    private String faceCustomParamsConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Industry")
    @com.aliyun.core.annotation.Validation(required = true)
    private String industry;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsDefault")
    private Boolean isDefault;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeywordConfig")
    private String keywordConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeConfig")
    private String knowledgeConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelCustomCategoryIds")
    private String labelCustomCategoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelCustomParamsConfig")
    private String labelCustomParamsConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelType")
    private String labelType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LabelVersion")
    private String labelVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LandmarkGroupIds")
    private String landmarkGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ObjectGroupIds")
    private String objectGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Scene")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scene;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateConfig")
    private String templateConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateName;

    private AddSmarttagTemplateRequest(Builder builder) {
        super(builder);
        this.analyseTypes = builder.analyseTypes;
        this.faceCategoryIds = builder.faceCategoryIds;
        this.faceCustomParamsConfig = builder.faceCustomParamsConfig;
        this.industry = builder.industry;
        this.isDefault = builder.isDefault;
        this.keywordConfig = builder.keywordConfig;
        this.knowledgeConfig = builder.knowledgeConfig;
        this.labelCustomCategoryIds = builder.labelCustomCategoryIds;
        this.labelCustomParamsConfig = builder.labelCustomParamsConfig;
        this.labelType = builder.labelType;
        this.labelVersion = builder.labelVersion;
        this.landmarkGroupIds = builder.landmarkGroupIds;
        this.objectGroupIds = builder.objectGroupIds;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.scene = builder.scene;
        this.templateConfig = builder.templateConfig;
        this.templateName = builder.templateName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddSmarttagTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyseTypes
     */
    public String getAnalyseTypes() {
        return this.analyseTypes;
    }

    /**
     * @return faceCategoryIds
     */
    public String getFaceCategoryIds() {
        return this.faceCategoryIds;
    }

    /**
     * @return faceCustomParamsConfig
     */
    public String getFaceCustomParamsConfig() {
        return this.faceCustomParamsConfig;
    }

    /**
     * @return industry
     */
    public String getIndustry() {
        return this.industry;
    }

    /**
     * @return isDefault
     */
    public Boolean getIsDefault() {
        return this.isDefault;
    }

    /**
     * @return keywordConfig
     */
    public String getKeywordConfig() {
        return this.keywordConfig;
    }

    /**
     * @return knowledgeConfig
     */
    public String getKnowledgeConfig() {
        return this.knowledgeConfig;
    }

    /**
     * @return labelCustomCategoryIds
     */
    public String getLabelCustomCategoryIds() {
        return this.labelCustomCategoryIds;
    }

    /**
     * @return labelCustomParamsConfig
     */
    public String getLabelCustomParamsConfig() {
        return this.labelCustomParamsConfig;
    }

    /**
     * @return labelType
     */
    public String getLabelType() {
        return this.labelType;
    }

    /**
     * @return labelVersion
     */
    public String getLabelVersion() {
        return this.labelVersion;
    }

    /**
     * @return landmarkGroupIds
     */
    public String getLandmarkGroupIds() {
        return this.landmarkGroupIds;
    }

    /**
     * @return objectGroupIds
     */
    public String getObjectGroupIds() {
        return this.objectGroupIds;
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
     * @return scene
     */
    public String getScene() {
        return this.scene;
    }

    /**
     * @return templateConfig
     */
    public String getTemplateConfig() {
        return this.templateConfig;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    public static final class Builder extends Request.Builder<AddSmarttagTemplateRequest, Builder> {
        private String analyseTypes; 
        private String faceCategoryIds; 
        private String faceCustomParamsConfig; 
        private String industry; 
        private Boolean isDefault; 
        private String keywordConfig; 
        private String knowledgeConfig; 
        private String labelCustomCategoryIds; 
        private String labelCustomParamsConfig; 
        private String labelType; 
        private String labelVersion; 
        private String landmarkGroupIds; 
        private String objectGroupIds; 
        private String ownerAccount; 
        private Long ownerId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String scene; 
        private String templateConfig; 
        private String templateName; 

        private Builder() {
            super();
        } 

        private Builder(AddSmarttagTemplateRequest request) {
            super(request);
            this.analyseTypes = request.analyseTypes;
            this.faceCategoryIds = request.faceCategoryIds;
            this.faceCustomParamsConfig = request.faceCustomParamsConfig;
            this.industry = request.industry;
            this.isDefault = request.isDefault;
            this.keywordConfig = request.keywordConfig;
            this.knowledgeConfig = request.knowledgeConfig;
            this.labelCustomCategoryIds = request.labelCustomCategoryIds;
            this.labelCustomParamsConfig = request.labelCustomParamsConfig;
            this.labelType = request.labelType;
            this.labelVersion = request.labelVersion;
            this.landmarkGroupIds = request.landmarkGroupIds;
            this.objectGroupIds = request.objectGroupIds;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.scene = request.scene;
            this.templateConfig = request.templateConfig;
            this.templateName = request.templateName;
        } 

        /**
         * <p>The analysis types. You can select multiple types and separate them with commas (,). The following types are supported: </p>
         * <blockquote>
         * <p>Make sure that the file to be analyzed contains the results of the selected analysis types. Otherwise, the query result may be empty. For example, if you select ocr as the analysis type but the uploaded image does not contain OCR results, an empty result is returned.</p>
         * </blockquote>
         * <ul>
         * <li><strong>ocr</strong>: recognizes labels from text in images.</li>
         * <li><strong>asr</strong>: recognizes labels from audio speech.</li>
         * <li><strong>classification</strong>: video categorization.</li>
         * <li><strong>shows</strong>: recognizes TV shows in videos.</li>
         * <li><strong>face</strong>: recognizes faces in videos or images.</li>
         * <li><strong>role</strong>: recognizes character roles in videos.</li>
         * <li><strong>object</strong>: recognizes objects in videos.</li>
         * <li><strong>tvstation</strong>: recognizes TV station logos in videos.</li>
         * <li><strong>action</strong>: recognizes action events in videos.</li>
         * <li><strong>emotion</strong>: recognizes facial expressions in videos.</li>
         * <li><strong>landmark</strong>: recognizes landmarks in videos.</li>
         * <li><strong>scene</strong>: recognizes scenarios in videos.</li>
         * <li><strong>movieIp</strong>: recognizes movie IPs in videos. This type is currently supported only in the China (Beijing) region.</li>
         * <li><strong>subtitle</strong>: caption fetch feature.</li>
         * </ul>
         * <p>The mapping between analysis types and billable items is as follows:</p>
         * <blockquote>
         * <p>Fees are generated for the analysis types enabled by configuring the smart tagging feature through this operation. For billing standards, see <a href="https://help.aliyun.com/document_detail/299952.html">Billable items</a>.</p>
         * </blockquote>
         * <ul>
         * <li>Video categorization and structured labels: All analysis types except face, ocr, and asr belong to this billable item. Fees are not accumulated.</li>
         * <li>Video face recognition: enabled when face is selected.</li>
         * <li>Video text recognition labels: enabled when ocr is selected.</li>
         * <li>Video speech recognition labels: enabled when asr is selected.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ocr</p>
         */
        public Builder analyseTypes(String analyseTypes) {
            this.putQueryParameter("AnalyseTypes", analyseTypes);
            this.analyseTypes = analyseTypes;
            return this;
        }

        /**
         * <p>The IDs of the face libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system face library IDs and custom face library IDs. The system face library IDs are as follows:</p>
         * <ul>
         * <li><strong>celebrity</strong>: celebrities.</li>
         * <li><strong>politician</strong>: political figures.</li>
         * <li><strong>sensitive</strong>: sensitive figures.</li>
         * </ul>
         * <p>For custom face library IDs, see <a href="https://help.aliyun.com/document_detail/187777.html">Register custom faces</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>celebrity</p>
         */
        public Builder faceCategoryIds(String faceCategoryIds) {
            this.putQueryParameter("FaceCategoryIds", faceCategoryIds);
            this.faceCategoryIds = faceCategoryIds;
            return this;
        }

        /**
         * <p>The parameters of the face algorithm in JSON string format. Currently, you can adjust the face detection threshold and face recognition threshold.</p>
         * <ul>
         * <li><p><strong>faceDetThreshold</strong>: the face detection threshold. The default value is 0.999. This parameter takes effect only for unknown face analysis.</p>
         * </li>
         * <li><p><strong>faceRegThreshold</strong>: the face recognition threshold. The default value is 0.9.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;faceDetThreshold&quot;:0.999, &quot;faceRegThreshold&quot;:0.9 }</p>
         */
        public Builder faceCustomParamsConfig(String faceCustomParamsConfig) {
            this.putQueryParameter("FaceCustomParamsConfig", faceCustomParamsConfig);
            this.faceCustomParamsConfig = faceCustomParamsConfig;
            return this;
        }

        /**
         * <p>The industry of the file to be analyzed. Default value: <strong>common</strong> (general industry). Select an appropriate industry so that the system can match the algorithm combinations suitable for the industry in the background. Valid values: </p>
         * <ul>
         * <li><strong>microVideo</strong>: short video industry.</li>
         * <li><strong>common</strong>: general industry.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>common</p>
         */
        public Builder industry(String industry) {
            this.putQueryParameter("Industry", industry);
            this.industry = industry;
            return this;
        }

        /**
         * <p>Specifies whether to set the template as the default template. If the template is set as the default template and no transcoding template is specified during transcoding, the default template is used. Valid values: <strong>true</strong> and <strong>false</strong>. Default value: <strong>false</strong>. An Alibaba Cloud account can have only one default template. An error is reported if you set multiple default templates.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isDefault(Boolean isDefault) {
            this.putQueryParameter("IsDefault", isDefault);
            this.isDefault = isDefault;
            return this;
        }

        /**
         * <p>The keyword tag configuration. The <strong>type</strong> field specifies the part-of-speech categories. You can select multiple categories and separate them with commas (,). The following categories are supported:</p>
         * <ul>
         * <li><p><strong>name</strong>: person name.</p>
         * </li>
         * <li><p><strong>location</strong>: location name.</p>
         * </li>
         * <li><p><strong>organization</strong>: organization name.</p>
         * </li>
         * <li><p><strong>other</strong>: other.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>If KeywordConfig is not passed, the Keyword field is invalid (not a JSON string), KeywordsConfig does not contain the type field, or the type field is invalid, keywords of all types are returned by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>&quot;type&quot;: &quot;name,location,organization,other&quot; }</p>
         */
        public Builder keywordConfig(String keywordConfig) {
            this.putQueryParameter("KeywordConfig", keywordConfig);
            this.keywordConfig = keywordConfig;
            return this;
        }

        /**
         * <p>The scope of knowledge graph information fields recognized in the returned tag results in Smart Tagging 2.0 and 2.0-custom modes. For more information about knowledge graph information, see <a href="https://help.aliyun.com/document_detail/356383.html">Knowledge graph fields in smart tagging operations</a>. If this parameter is not specified, is empty, or is invalid (not a JSON string), the following fields are returned by default:</p>
         * <ul>
         * <li><p>movie:</p>
         * <ul>
         * <li><p>name: the IP name.</p>
         * </li>
         * <li><p>alias: the IP alias.</p>
         * </li>
         * <li><p>chnl: the category.</p>
         * </li>
         * <li><p>genre: the genre.</p>
         * </li>
         * <li><p>country: the producing country or region.</p>
         * </li>
         * <li><p>language: the language.</p>
         * </li>
         * <li><p>releaseYear: the release year.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>music:</p>
         * <ul>
         * <li>songName: the song name.</li>
         * <li>artistName: the artist name.</li>
         * <li>artistArea: the region of the artist, such as Chinese, Japanese, Korean, European and American, or other.</li>
         * <li>albumName: the album name.</li>
         * </ul>
         * </li>
         * <li><p>person:</p>
         * <ul>
         * <li>name: the name.</li>
         * <li>gender: the gender.</li>
         * <li>citizenship: the citizenship.</li>
         * <li>occupation: the occupation.</li>
         * <li>classification: the classification.</li>
         * <li>nationality: the nationality.</li>
         * <li>birthPlace: the birthplace.</li>
         * <li>birthDate: the birth date.</li>
         * </ul>
         * </li>
         * <li><p>landmark:</p>
         * <ul>
         * <li>name: the name.</li>
         * <li>nameEn: the English name.</li>
         * <li>description: the description.</li>
         * <li>address: the address.</li>
         * </ul>
         * </li>
         * <li><p>item:</p>
         * <ul>
         * <li>brandName: the brand name.</li>
         * <li>finegrainName: the fine-grained description.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;movie&quot;:&quot;name,alias,chnl,genre&quot;, &quot;music&quot;:&quot;songName,artistName&quot;, &quot;person&quot;:&quot;name,gender&quot; }</p>
         */
        public Builder knowledgeConfig(String knowledgeConfig) {
            this.putQueryParameter("KnowledgeConfig", knowledgeConfig);
            this.knowledgeConfig = knowledgeConfig;
            return this;
        }

        /**
         * <p>The IDs of the custom tag libraries used for recognition. You can select multiple IDs and separate them with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>ab<em><strong>cd,ef</strong></em>hi</p>
         */
        public Builder labelCustomCategoryIds(String labelCustomCategoryIds) {
            this.putQueryParameter("LabelCustomCategoryIds", labelCustomCategoryIds);
            this.labelCustomCategoryIds = labelCustomCategoryIds;
            return this;
        }

        /**
         * <p>The parameter settings for additional custom label libraries. Currently, only threshold settings are supported.
         * {&quot;threshold&quot;: xxx}</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;threshold&quot;: 0.4}</p>
         */
        public Builder labelCustomParamsConfig(String labelCustomParamsConfig) {
            this.putQueryParameter("LabelCustomParamsConfig", labelCustomParamsConfig);
            this.labelCustomParamsConfig = labelCustomParamsConfig;
            return this;
        }

        /**
         * <p>The tagging type. The following types are supported:</p>
         * <ul>
         * <li><p><strong>auto</strong>: machine tagging.</p>
         * </li>
         * <li><p><strong>hmi</strong>: human-machine collaboration.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hmi</p>
         */
        public Builder labelType(String labelType) {
            this.putQueryParameter("LabelType", labelType);
            this.labelType = labelType;
            return this;
        }

        /**
         * <p>The smart tagging version. Default value: 1.0. Valid values:</p>
         * <ul>
         * <li><p>1.0: Smart Tagging 1.0.</p>
         * </li>
         * <li><p>2.0: Smart Tagging 2.0 (CPV tags).</p>
         * </li>
         * <li><p>2.0-custom: Smart Tagging 2.0-custom (custom model for CPV tags).</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        public Builder labelVersion(String labelVersion) {
            this.putQueryParameter("LabelVersion", labelVersion);
            this.labelVersion = labelVersion;
            return this;
        }

        /**
         * <p>The IDs of the landmark libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system landmark library IDs and custom landmark library IDs. The system landmark library IDs are as follows:</p>
         * <ul>
         * <li>common: general.</li>
         * </ul>
         * <p>For custom landmark library IDs, see <a href="https://help.aliyun.com/document_detail/451182.html">Register custom entity photos</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>common</p>
         */
        public Builder landmarkGroupIds(String landmarkGroupIds) {
            this.putQueryParameter("LandmarkGroupIds", landmarkGroupIds);
            this.landmarkGroupIds = landmarkGroupIds;
            return this;
        }

        /**
         * <p>The IDs of the object libraries used for recognition. You can select multiple IDs and separate them with commas (,). You can specify system object library IDs and custom object library IDs. The system object library IDs are as follows:</p>
         * <ul>
         * <li><p><strong>general</strong>: general.</p>
         * </li>
         * <li><p><strong>item</strong>: commodities.</p>
         * </li>
         * <li><p><strong>weapon</strong>: weapons.</p>
         * </li>
         * <li><p><strong>animal</strong>: animals.</p>
         * </li>
         * </ul>
         * <p>For custom object library IDs, see <a href="https://help.aliyun.com/document_detail/451180.html">Register custom entities</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>general,item,weapon,animal</p>
         */
        public Builder objectGroupIds(String objectGroupIds) {
            this.putQueryParameter("ObjectGroupIds", objectGroupIds);
            this.objectGroupIds = objectGroupIds;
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
         * <p>The scenarios of the file to be analyzed. Select appropriate scenarios so that the system can match the applicable algorithm combinations in the background. Valid values:</p>
         * <ul>
         * <li><p><strong>search</strong>: search scenario.</p>
         * </li>
         * <li><p><strong>recommend</strong>: recommendation scenario.</p>
         * </li>
         * <li><p>Default value: <strong>search</strong>.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>search</p>
         */
        public Builder scene(String scene) {
            this.putQueryParameter("Scene", scene);
            this.scene = scene;
            return this;
        }

        /**
         * <p>The smart tagging template configuration, passed as a JSON string. Configuration items include the industry, scenarios, and analysis types. The passed configuration items overwrite the corresponding original configurations in the template.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Industry&quot;:&quot;common&quot;,&quot;Scene&quot;:&quot;search&quot;,&quot;AnalyseTypes&quot;:&quot;ocr,asr,nlp&quot;}</p>
         */
        public Builder templateConfig(String templateConfig) {
            this.putQueryParameter("TemplateConfig", templateConfig);
            this.templateConfig = templateConfig;
            return this;
        }

        /**
         * <p>The custom template name. The name can contain Chinese and English characters and must be up to 120 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>template-example-****</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("TemplateName", templateName);
            this.templateName = templateName;
            return this;
        }

        @Override
        public AddSmarttagTemplateRequest build() {
            return new AddSmarttagTemplateRequest(this);
        } 

    } 

}
