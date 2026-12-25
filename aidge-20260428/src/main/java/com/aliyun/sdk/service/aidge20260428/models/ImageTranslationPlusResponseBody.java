// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aidge20260428.models;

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
 * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
 *
 * <p>ImageTranslationPlusResponseBody</p>
 */
public class ImageTranslationPlusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ImageTranslationPlusResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImageTranslationPlusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ImageTranslationPlusResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. This parameter is not returned for successful calls.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The submission result of the asynchronous task.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message. This parameter is not returned for successful calls.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>E1AD60F1-BAC7-546B-9533-E7AD02B16E3F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful. Valid values:</p>
         * <ul>
         * <li>true: The call is successful.</li>
         * <li>false: The call fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ImageTranslationPlusResponseBody build() {
            return new ImageTranslationPlusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>ImageTranslationPlusResponseBody</p>
     */
    public static class ResultList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        private ResultList(Builder builder) {
            this.fileUrl = builder.fileUrl;
            this.language = builder.language;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResultList create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        public static final class Builder {
            private String fileUrl; 
            private String language; 

            private Builder() {
            } 

            private Builder(ResultList model) {
                this.fileUrl = model.fileUrl;
                this.language = model.language;
            } 

            /**
             * <p>The URL of the translated image.</p>
             * 
             * <strong>example:</strong>
             * <p>Image information</p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            /**
             * <p>The translation language.</p>
             * 
             * <strong>example:</strong>
             * <p>en</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            public ResultList build() {
                return new ResultList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>ImageTranslationPlusResponseBody</p>
     */
    public static class GenFiles extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EditInfo")
        private String editInfo;

        @com.aliyun.core.annotation.NameInMap("ResultList")
        private java.util.List<ResultList> resultList;

        @com.aliyun.core.annotation.NameInMap("SrcImage")
        private String srcImage;

        private GenFiles(Builder builder) {
            this.editInfo = builder.editInfo;
            this.resultList = builder.resultList;
            this.srcImage = builder.srcImage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GenFiles create() {
            return builder().build();
        }

        /**
         * @return editInfo
         */
        public String getEditInfo() {
            return this.editInfo;
        }

        /**
         * @return resultList
         */
        public java.util.List<ResultList> getResultList() {
            return this.resultList;
        }

        /**
         * @return srcImage
         */
        public String getSrcImage() {
            return this.srcImage;
        }

        public static final class Builder {
            private String editInfo; 
            private java.util.List<ResultList> resultList; 
            private String srcImage; 

            private Builder() {
            } 

            private Builder(GenFiles model) {
                this.editInfo = model.editInfo;
                this.resultList = model.resultList;
                this.srcImage = model.srcImage;
            } 

            /**
             * <p>The editor details.</p>
             * 
             * <strong>example:</strong>
             * <p>Layer information</p>
             */
            public Builder editInfo(String editInfo) {
                this.editInfo = editInfo;
                return this;
            }

            /**
             * <p>The layer information result.</p>
             */
            public Builder resultList(java.util.List<ResultList> resultList) {
                this.resultList = resultList;
                return this;
            }

            /**
             * <p>The URL of the image.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder srcImage(String srcImage) {
                this.srcImage = srcImage;
                return this;
            }

            public GenFiles build() {
                return new GenFiles(this);
            } 

        } 

    }
    /**
     * 
     * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>ImageTranslationPlusResponseBody</p>
     */
    public static class DataResultList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private String fileUrl;

        private DataResultList(Builder builder) {
            this.fileUrl = builder.fileUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataResultList create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public String getFileUrl() {
            return this.fileUrl;
        }

        public static final class Builder {
            private String fileUrl; 

            private Builder() {
            } 

            private Builder(DataResultList model) {
                this.fileUrl = model.fileUrl;
            } 

            /**
             * <p>The file path.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://img.alicdn.com/example.png">https://img.alicdn.com/example.png</a></p>
             */
            public Builder fileUrl(String fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            public DataResultList build() {
                return new DataResultList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>ImageTranslationPlusResponseBody</p>
     */
    public static class UsageMap extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProcessedImageCount")
        private Long processedImageCount;

        private UsageMap(Builder builder) {
            this.processedImageCount = builder.processedImageCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UsageMap create() {
            return builder().build();
        }

        /**
         * @return processedImageCount
         */
        public Long getProcessedImageCount() {
            return this.processedImageCount;
        }

        public static final class Builder {
            private Long processedImageCount; 

            private Builder() {
            } 

            private Builder(UsageMap model) {
                this.processedImageCount = model.processedImageCount;
            } 

            /**
             * <p>The number of processed images.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder processedImageCount(Long processedImageCount) {
                this.processedImageCount = processedImageCount;
                return this;
            }

            public UsageMap build() {
                return new UsageMap(this);
            } 

        } 

    }
    /**
     * 
     * {@link ImageTranslationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>ImageTranslationPlusResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GenFiles")
        private java.util.List<GenFiles> genFiles;

        @com.aliyun.core.annotation.NameInMap("ResultList")
        private java.util.List<DataResultList> resultList;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("UsageMap")
        private UsageMap usageMap;

        private Data(Builder builder) {
            this.genFiles = builder.genFiles;
            this.resultList = builder.resultList;
            this.taskId = builder.taskId;
            this.usageMap = builder.usageMap;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return genFiles
         */
        public java.util.List<GenFiles> getGenFiles() {
            return this.genFiles;
        }

        /**
         * @return resultList
         */
        public java.util.List<DataResultList> getResultList() {
            return this.resultList;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return usageMap
         */
        public UsageMap getUsageMap() {
            return this.usageMap;
        }

        public static final class Builder {
            private java.util.List<GenFiles> genFiles; 
            private java.util.List<DataResultList> resultList; 
            private String taskId; 
            private UsageMap usageMap; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.genFiles = model.genFiles;
                this.resultList = model.resultList;
                this.taskId = model.taskId;
                this.usageMap = model.usageMap;
            } 

            /**
             * <p>The editor protocol information. This parameter is returned only when UseImageEditor is set to true.</p>
             */
            public Builder genFiles(java.util.List<GenFiles> genFiles) {
                this.genFiles = genFiles;
                return this;
            }

            /**
             * <p>The translated image result.</p>
             */
            public Builder resultList(java.util.List<DataResultList> resultList) {
                this.resultList = resultList;
                return this;
            }

            /**
             * <p>The ID of the asynchronous task. You can use this ID to poll the result by calling the queryTaskResult operation.</p>
             * 
             * <strong>example:</strong>
             * <p>task-abc123</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The usage information, which includes the number of processed images.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ProcessedImageCount&quot;:1}</p>
             */
            public Builder usageMap(UsageMap usageMap) {
                this.usageMap = usageMap;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
