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
 * {@link QuerySmarttagTemplateListResponseBody} extends {@link TeaModel}
 *
 * <p>QuerySmarttagTemplateListResponseBody</p>
 */
public class QuerySmarttagTemplateListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Templates")
    private Templates templates;

    private QuerySmarttagTemplateListResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.templates = builder.templates;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySmarttagTemplateListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return templates
     */
    public Templates getTemplates() {
        return this.templates;
    }

    public static final class Builder {
        private String requestId; 
        private Templates templates; 

        private Builder() {
        } 

        private Builder(QuerySmarttagTemplateListResponseBody model) {
            this.requestId = model.requestId;
            this.templates = model.templates;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5210DBB0-E327-4D45-ADBC-0B83C8796E26</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Templates.
         */
        public Builder templates(Templates templates) {
            this.templates = templates;
            return this;
        }

        public QuerySmarttagTemplateListResponseBody build() {
            return new QuerySmarttagTemplateListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QuerySmarttagTemplateListResponseBody} extends {@link TeaModel}
     *
     * <p>QuerySmarttagTemplateListResponseBody</p>
     */
    public static class Template extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyseTypes")
        private String analyseTypes;

        @com.aliyun.core.annotation.NameInMap("FaceCategoryIds")
        private String faceCategoryIds;

        @com.aliyun.core.annotation.NameInMap("FaceCustomParamsConfig")
        private String faceCustomParamsConfig;

        @com.aliyun.core.annotation.NameInMap("Industry")
        private String industry;

        @com.aliyun.core.annotation.NameInMap("IsDefault")
        private Boolean isDefault;

        @com.aliyun.core.annotation.NameInMap("KeywordConfig")
        private String keywordConfig;

        @com.aliyun.core.annotation.NameInMap("KnowledgeConfig")
        private String knowledgeConfig;

        @com.aliyun.core.annotation.NameInMap("LabelType")
        private String labelType;

        @com.aliyun.core.annotation.NameInMap("LabelVersion")
        private String labelVersion;

        @com.aliyun.core.annotation.NameInMap("LandmarkGroupIds")
        private String landmarkGroupIds;

        @com.aliyun.core.annotation.NameInMap("ObjectGroupIds")
        private String objectGroupIds;

        @com.aliyun.core.annotation.NameInMap("Scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("TemplateName")
        private String templateName;

        private Template(Builder builder) {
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
            this.scene = builder.scene;
            this.templateId = builder.templateId;
            this.templateName = builder.templateName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Template create() {
            return builder().build();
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
         * @return scene
         */
        public String getScene() {
            return this.scene;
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

        public static final class Builder {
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
            private String scene; 
            private String templateId; 
            private String templateName; 

            private Builder() {
            } 

            private Builder(Template model) {
                this.analyseTypes = model.analyseTypes;
                this.faceCategoryIds = model.faceCategoryIds;
                this.faceCustomParamsConfig = model.faceCustomParamsConfig;
                this.industry = model.industry;
                this.isDefault = model.isDefault;
                this.keywordConfig = model.keywordConfig;
                this.knowledgeConfig = model.knowledgeConfig;
                this.labelType = model.labelType;
                this.labelVersion = model.labelVersion;
                this.landmarkGroupIds = model.landmarkGroupIds;
                this.objectGroupIds = model.objectGroupIds;
                this.scene = model.scene;
                this.templateId = model.templateId;
                this.templateName = model.templateName;
            } 

            /**
             * AnalyseTypes.
             */
            public Builder analyseTypes(String analyseTypes) {
                this.analyseTypes = analyseTypes;
                return this;
            }

            /**
             * FaceCategoryIds.
             */
            public Builder faceCategoryIds(String faceCategoryIds) {
                this.faceCategoryIds = faceCategoryIds;
                return this;
            }

            /**
             * FaceCustomParamsConfig.
             */
            public Builder faceCustomParamsConfig(String faceCustomParamsConfig) {
                this.faceCustomParamsConfig = faceCustomParamsConfig;
                return this;
            }

            /**
             * Industry.
             */
            public Builder industry(String industry) {
                this.industry = industry;
                return this;
            }

            /**
             * IsDefault.
             */
            public Builder isDefault(Boolean isDefault) {
                this.isDefault = isDefault;
                return this;
            }

            /**
             * KeywordConfig.
             */
            public Builder keywordConfig(String keywordConfig) {
                this.keywordConfig = keywordConfig;
                return this;
            }

            /**
             * KnowledgeConfig.
             */
            public Builder knowledgeConfig(String knowledgeConfig) {
                this.knowledgeConfig = knowledgeConfig;
                return this;
            }

            /**
             * LabelType.
             */
            public Builder labelType(String labelType) {
                this.labelType = labelType;
                return this;
            }

            /**
             * LabelVersion.
             */
            public Builder labelVersion(String labelVersion) {
                this.labelVersion = labelVersion;
                return this;
            }

            /**
             * LandmarkGroupIds.
             */
            public Builder landmarkGroupIds(String landmarkGroupIds) {
                this.landmarkGroupIds = landmarkGroupIds;
                return this;
            }

            /**
             * ObjectGroupIds.
             */
            public Builder objectGroupIds(String objectGroupIds) {
                this.objectGroupIds = objectGroupIds;
                return this;
            }

            /**
             * Scene.
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * TemplateId.
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * TemplateName.
             */
            public Builder templateName(String templateName) {
                this.templateName = templateName;
                return this;
            }

            public Template build() {
                return new Template(this);
            } 

        } 

    }
    /**
     * 
     * {@link QuerySmarttagTemplateListResponseBody} extends {@link TeaModel}
     *
     * <p>QuerySmarttagTemplateListResponseBody</p>
     */
    public static class Templates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Template")
        private java.util.List<Template> template;

        private Templates(Builder builder) {
            this.template = builder.template;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Templates create() {
            return builder().build();
        }

        /**
         * @return template
         */
        public java.util.List<Template> getTemplate() {
            return this.template;
        }

        public static final class Builder {
            private java.util.List<Template> template; 

            private Builder() {
            } 

            private Builder(Templates model) {
                this.template = model.template;
            } 

            /**
             * Template.
             */
            public Builder template(java.util.List<Template> template) {
                this.template = template;
                return this;
            }

            public Templates build() {
                return new Templates(this);
            } 

        } 

    }
}
