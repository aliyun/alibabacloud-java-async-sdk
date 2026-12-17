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
 * {@link UpdateSmarttagTemplateRequest} extends {@link RequestModel}
 *
 * <p>UpdateSmarttagTemplateRequest</p>
 */
public class UpdateSmarttagTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyseTypes")
    private String analyseTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FaceCategoryIds")
    private String faceCategoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FaceCustomParamsConfig")
    private String faceCustomParamsConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Industry")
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
    private String scene;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateConfig")
    private String templateConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    private UpdateSmarttagTemplateRequest(Builder builder) {
        super(builder);
        this.analyseTypes = builder.analyseTypes;
        this.faceCategoryIds = builder.faceCategoryIds;
        this.faceCustomParamsConfig = builder.faceCustomParamsConfig;
        this.industry = builder.industry;
        this.isDefault = builder.isDefault;
        this.keywordConfig = builder.keywordConfig;
        this.knowledgeConfig = builder.knowledgeConfig;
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
        this.templateId = builder.templateId;
        this.templateName = builder.templateName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSmarttagTemplateRequest create() {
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
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    public static final class Builder extends Request.Builder<UpdateSmarttagTemplateRequest, Builder> {
        private String analyseTypes; 
        private String faceCategoryIds; 
        private String faceCustomParamsConfig; 
        private String industry; 
        private Boolean isDefault; 
        private String keywordConfig; 
        private String knowledgeConfig; 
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
        private String templateId; 
        private String templateName; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSmarttagTemplateRequest request) {
            super(request);
            this.analyseTypes = request.analyseTypes;
            this.faceCategoryIds = request.faceCategoryIds;
            this.faceCustomParamsConfig = request.faceCustomParamsConfig;
            this.industry = request.industry;
            this.isDefault = request.isDefault;
            this.keywordConfig = request.keywordConfig;
            this.knowledgeConfig = request.knowledgeConfig;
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
            this.templateId = request.templateId;
            this.templateName = request.templateName;
        } 

        /**
         * <p>The analysis types. You can specify multiple types and separate them with commas (,). Valid values:</p>
         * <ul>
         * <li><p><strong>ocr</strong>: recognizes labels from text in images.</p>
         * </li>
         * <li><p><strong>asr</strong>: recognizes labels from audio speech.</p>
         * </li>
         * <li><p><strong>classification</strong>: video categorization.</p>
         * </li>
         * <li><p><strong>shows</strong>: recognizes TV shows in videos.</p>
         * </li>
         * <li><p><strong>face</strong>: recognizes faces in videos.</p>
         * </li>
         * <li><p><strong>role</strong>: recognizes character roles in videos.</p>
         * </li>
         * <li><p><strong>object</strong>: recognizes objects in videos.</p>
         * </li>
         * <li><p><strong>tvstation</strong>: recognizes TV station logos in videos.</p>
         * </li>
         * <li><p><strong>action</strong>: recognizes actions and events in videos.</p>
         * </li>
         * <li><p><strong>emotion</strong>: recognizes facial expressions in videos.</p>
         * </li>
         * <li><p><strong>landmark</strong>: recognizes landmarks in videos.</p>
         * </li>
         * <li><p><strong>scene</strong>: recognizes scenarios in videos.</p>
         * </li>
         * <li><p><strong>movielp</strong>: recognizes movie IPs in videos.</p>
         * </li>
         * <li><p><strong>subtitle</strong>: the caption fetch feature.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ocr,asr</p>
         */
        public Builder analyseTypes(String analyseTypes) {
            this.putQueryParameter("AnalyseTypes", analyseTypes);
            this.analyseTypes = analyseTypes;
            return this;
        }

        /**
         * <p>The IDs of the face libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system face library IDs and custom face library IDs. The system face library IDs are as follows:</p>
         * <ul>
         * <li><strong>celebrity</strong>: celebrities.</li>
         * <li><strong>politician</strong>: politicians.</li>
         * <li><strong>sensitive</strong>: sensitive figures.</li>
         * </ul>
         * <p>Default value: <strong>celebrity</strong>, <strong>politician</strong>, and <strong>sensitive</strong>.</p>
         * <blockquote>
         * <p>For more information about custom face library IDs, see <a href="https://help.aliyun.com/document_detail/187777.html">Custom face API description</a>.</p>
         * </blockquote>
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
         * <p>The parameters for the face algorithm in JSON string format. Currently, the face detection threshold and face recognition threshold are supported.</p>
         * <ul>
         * <li><p><strong>faceDetThreshold</strong>: the face detection threshold. Default value: 0.999. This parameter takes effect only for unknown face analysis.</p>
         * </li>
         * <li><p><strong>faceRegThreshold</strong>: the face recognition threshold. Default value: 0.9.</p>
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
         * <p>The industry of the file to be analyzed. Default value: <strong>common</strong> (general industry). Select an appropriate industry so that the system can match the algorithm combination applicable to the industry in the background. Valid values: </p>
         * <ul>
         * <li><strong>microVideo</strong>: short video industry.</li>
         * <li><strong>common</strong>: general industry.</li>
         * </ul>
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
         * <p>Specifies whether the template is the default template. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * <p>Default value: <strong>false</strong>. A user can have only one default template.</p>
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
         * <p>The keyword tag configuration. The type parameter specifies the part-of-speech categories. You can specify multiple categories and separate them with commas (,). Valid values:</p>
         * <ul>
         * <li><p>name: person name</p>
         * </li>
         * <li><p>location: location name</p>
         * </li>
         * <li><p>organization: organization name</p>
         * </li>
         * <li><p>other: other</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>If KeywordConfig is not passed, the Keyword field is invalid (not a JSON string), KeywordsConfig does not contain the type field, or the type field is invalid, keywords of all types are returned by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;type&quot;: &quot;name,location,organization,other&quot; }</p>
         */
        public Builder keywordConfig(String keywordConfig) {
            this.putQueryParameter("KeywordConfig", keywordConfig);
            this.keywordConfig = keywordConfig;
            return this;
        }

        /**
         * <p>The field scope of the knowledge graph information recognized in the returned tag results in Smart Tag 2.0 and 2.0-custom modes. For more information about the knowledge graph, see <a href="https://help.aliyun.com/document_detail/356383.html">Description of knowledge graph fields in smart tag operations</a>. If this parameter is not specified, is empty, or is invalid (not a JSON string), the following fields are returned by default:</p>
         * <ul>
         * <li><p>movie:</p>
         * <ul>
         * <li><p>name: IP name</p>
         * </li>
         * <li><p>alias: IP alias</p>
         * </li>
         * <li><p>chnl: category</p>
         * </li>
         * <li><p>genre: genre</p>
         * </li>
         * <li><p>country: producing country or region</p>
         * </li>
         * <li><p>language: language</p>
         * </li>
         * <li><p>releaseYear: release year</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>music:</p>
         * <ul>
         * <li>songName: song name</li>
         * <li>artistName: artist name</li>
         * <li>artistArea: artist region, such as Chinese, Japanese, Korean, European and American, or other</li>
         * <li>albumName: album name</li>
         * </ul>
         * </li>
         * <li><p>person:</p>
         * <ul>
         * <li>name: name</li>
         * <li>gender: gender</li>
         * <li>citizenship: nationality</li>
         * <li>occupation: occupation</li>
         * <li>classification: category</li>
         * <li>nationality: ethnicity</li>
         * <li>birthPlace: birthplace</li>
         * <li>birthDate: date of birth</li>
         * </ul>
         * </li>
         * <li><p>landmark:</p>
         * <ul>
         * <li>name: name</li>
         * <li>nameEn: English name</li>
         * <li>description: description</li>
         * <li>address: address</li>
         * </ul>
         * </li>
         * <li><p>item:</p>
         * <ul>
         * <li>brandName: brand</li>
         * <li>finegrainName: fine-grained description</li>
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
         * <p>The tagging type. Default value: <strong>auto</strong>. Valid values:</p>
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
         * <p>The smart tag version. Default value: 1.0. Valid values:</p>
         * <ul>
         * <li><p>1.0: Smart Tag 1.0.</p>
         * </li>
         * <li><p>2.0: Smart Tag 2.0 (CPV tags).</p>
         * </li>
         * <li><p>2.0-custom: Smart Tag 2.0-custom (custom model for CPV tags).</p>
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
         * <p>The IDs of the landmark libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system landmark library IDs and custom landmark library IDs. The system landmark library IDs are as follows:</p>
         * <ul>
         * <li><p><strong>common</strong>: general.</p>
         * </li>
         * <li><p>For more information about custom landmark library IDs, see the description of the <a href="https://help.aliyun.com/document_detail/451182.html">Register custom entity photo</a> operation.</p>
         * </li>
         * </ul>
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
         * <p>The IDs of the object libraries used for recognition. You can specify multiple IDs and separate them with commas (,). You can specify system object library IDs and custom object library IDs. The system object library IDs are as follows:</p>
         * <ul>
         * <li><p><strong>general</strong>: general.</p>
         * </li>
         * <li><p><strong>item</strong>: commodities.</p>
         * </li>
         * <li><p><strong>weapon</strong>: weapons.</p>
         * </li>
         * <li><p><strong>animal</strong>: animals.</p>
         * </li>
         * <li><p>For more information about custom object library IDs, see the description of the <a href="https://help.aliyun.com/document_detail/451180.html">Register custom entity</a> operation.</p>
         * </li>
         * </ul>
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
         * <p>The scenario. Select an appropriate scenario so that the system can match the applicable algorithm combination in the background. Valid values:</p>
         * <ul>
         * <li><p><strong>search</strong>: search scenario.</p>
         * </li>
         * <li><p><strong>recommend</strong>: recommendation scenario.</p>
         * </li>
         * <li><p>Default value: <strong>search</strong>.</p>
         * </li>
         * </ul>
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
         * <p>The smart tag template configuration in JSON character string format. Configuration items include the industry, scenarios, and analysis types. The passed configuration items overwrite the corresponding original configurations in the template.</p>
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
         * <p>The template ID. You can obtain the ID from the response parameters of the <a href="https://help.aliyun.com/document_detail/187759.html">Add template</a> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>05de22f255284c7a8d2aab535dde****</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The custom template name. The name can contain Chinese and English characters and must be up to 120 characters in length.</p>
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
        public UpdateSmarttagTemplateRequest build() {
            return new UpdateSmarttagTemplateRequest(this);
        } 

    } 

}
