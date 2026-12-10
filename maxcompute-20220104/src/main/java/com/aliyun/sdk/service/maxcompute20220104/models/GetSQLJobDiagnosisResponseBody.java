// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetSQLJobDiagnosisResponseBody} extends {@link TeaModel}
 *
 * <p>GetSQLJobDiagnosisResponseBody</p>
 */
public class GetSQLJobDiagnosisResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetSQLJobDiagnosisResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSQLJobDiagnosisResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetSQLJobDiagnosisResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The diagnostic results of the SQL job.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetSQLJobDiagnosisResponseBody build() {
            return new GetSQLJobDiagnosisResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSQLJobDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetSQLJobDiagnosisResponseBody</p>
     */
    public static class SceneResults extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("params")
        private java.util.Map<String, String> params;

        @com.aliyun.core.annotation.NameInMap("scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("sceneTag")
        private String sceneTag;

        @com.aliyun.core.annotation.NameInMap("summary")
        private String summary;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private SceneResults(Builder builder) {
            this.description = builder.description;
            this.params = builder.params;
            this.scene = builder.scene;
            this.sceneTag = builder.sceneTag;
            this.summary = builder.summary;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SceneResults create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return params
         */
        public java.util.Map<String, String> getParams() {
            return this.params;
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return sceneTag
         */
        public String getSceneTag() {
            return this.sceneTag;
        }

        /**
         * @return summary
         */
        public String getSummary() {
            return this.summary;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String description; 
            private java.util.Map<String, String> params; 
            private String scene; 
            private String sceneTag; 
            private String summary; 
            private String type; 

            private Builder() {
            } 

            private Builder(SceneResults model) {
                this.description = model.description;
                this.params = model.params;
                this.scene = model.scene;
                this.sceneTag = model.sceneTag;
                this.summary = model.summary;
                this.type = model.type;
            } 

            /**
             * <p>The detailed diagnostic description for the current scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>The column example_column cannot be parsed. Check whether the column exists and whether the column name in the query statement is correct</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The parameters of the diagnostic scenario. The key is the parameter name of the description template, and the value is the text used for display.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder params(java.util.Map<String, String> params) {
                this.params = params;
                return this;
            }

            /**
             * <p>The display name of the diagnostic scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>Syntax parsing exception</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The identifier of the job diagnostic scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>SemanticAnalysisException</p>
             */
            public Builder sceneTag(String sceneTag) {
                this.sceneTag = sceneTag;
                return this;
            }

            /**
             * <p>The summary of the diagnostic results for the current scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>ODPS-0130071: Semantic analysis exception - column example_column cannot be resolved</p>
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            /**
             * <p>The type of the diagnostic scenario, such as WARNING or ERROR.</p>
             * 
             * <strong>example:</strong>
             * <p>WARNING</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SceneResults build() {
                return new SceneResults(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSQLJobDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetSQLJobDiagnosisResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("jobInsightId")
        private String jobInsightId;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("sceneResults")
        private java.util.List<SceneResults> sceneResults;

        private Data(Builder builder) {
            this.instanceId = builder.instanceId;
            this.jobInsightId = builder.jobInsightId;
            this.projectName = builder.projectName;
            this.sceneResults = builder.sceneResults;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return jobInsightId
         */
        public String getJobInsightId() {
            return this.jobInsightId;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return sceneResults
         */
        public java.util.List<SceneResults> getSceneResults() {
            return this.sceneResults;
        }

        public static final class Builder {
            private String instanceId; 
            private String jobInsightId; 
            private String projectName; 
            private java.util.List<SceneResults> sceneResults; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.instanceId = model.instanceId;
                this.jobInsightId = model.jobInsightId;
                this.projectName = model.projectName;
                this.sceneResults = model.sceneResults;
            } 

            /**
             * <p>The ID of the diagnosed job instance.</p>
             * 
             * <strong>example:</strong>
             * <p>20250101000000000g0000000001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The real-time diagnostic task ID.</p>
             * 
             * <strong>example:</strong>
             * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
             */
            public Builder jobInsightId(String jobInsightId) {
                this.jobInsightId = jobInsightId;
                return this;
            }

            /**
             * <p>The name of the project to which the diagnosed job belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The list of results for job diagnostic scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder sceneResults(java.util.List<SceneResults> sceneResults) {
                this.sceneResults = sceneResults;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
