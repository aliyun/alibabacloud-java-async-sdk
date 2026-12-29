// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link ListTranslationTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListTranslationTasksResponseBody</p>
 */
public class ListTranslationTasksResponseBody extends TeaModel {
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

    private ListTranslationTasksResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTranslationTasksResponseBody create() {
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

        private Builder(ListTranslationTasksResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>50ABF118-2F9D-51DF-B1FB-1E389817DC47</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListTranslationTasksResponseBody build() {
            return new ListTranslationTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTranslationTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTranslationTasksResponseBody</p>
     */
    public static class Categories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Limit")
        private Integer limit;

        @com.aliyun.core.annotation.NameInMap("ProcessingTaskCount")
        private Long processingTaskCount;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Categories(Builder builder) {
            this.limit = builder.limit;
            this.processingTaskCount = builder.processingTaskCount;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Categories create() {
            return builder().build();
        }

        /**
         * @return limit
         */
        public Integer getLimit() {
            return this.limit;
        }

        /**
         * @return processingTaskCount
         */
        public Long getProcessingTaskCount() {
            return this.processingTaskCount;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer limit; 
            private Long processingTaskCount; 
            private String type; 

            private Builder() {
            } 

            private Builder(Categories model) {
                this.limit = model.limit;
                this.processingTaskCount = model.processingTaskCount;
                this.type = model.type;
            } 

            /**
             * <p>The concurrency limit for the current member in this category.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder limit(Integer limit) {
                this.limit = limit;
                return this;
            }

            /**
             * <p>The number of tasks being processed in this category. Each simultaneous interpretation session is counted as one task.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder processingTaskCount(Long processingTaskCount) {
                this.processingTaskCount = processingTaskCount;
                return this;
            }

            /**
             * <p>The task category. Valid values: OFFICE, PDF_IMAGE, VIDEO, and REALTIME.</p>
             * 
             * <strong>example:</strong>
             * <p>OFFICE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Categories build() {
                return new Categories(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTranslationTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTranslationTasksResponseBody</p>
     */
    public static class Concurrency extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Categories")
        private java.util.List<Categories> categories;

        @com.aliyun.core.annotation.NameInMap("SeatTier")
        private String seatTier;

        private Concurrency(Builder builder) {
            this.categories = builder.categories;
            this.seatTier = builder.seatTier;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Concurrency create() {
            return builder().build();
        }

        /**
         * @return categories
         */
        public java.util.List<Categories> getCategories() {
            return this.categories;
        }

        /**
         * @return seatTier
         */
        public String getSeatTier() {
            return this.seatTier;
        }

        public static final class Builder {
            private java.util.List<Categories> categories; 
            private String seatTier; 

            private Builder() {
            } 

            private Builder(Concurrency model) {
                this.categories = model.categories;
                this.seatTier = model.seatTier;
            } 

            /**
             * <p>The concurrency limit and actual usage of translation tasks in each category for the current member.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Type&quot;:&quot;OFFICE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:1},{&quot;Type&quot;:&quot;PDF_IMAGE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0},{&quot;Type&quot;:&quot;VIDEO&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0},{&quot;Type&quot;:&quot;REALTIME&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0}]</p>
             */
            public Builder categories(java.util.List<Categories> categories) {
                this.categories = categories;
                return this;
            }

            /**
             * <p>The seat tier. Valid values: FREE, PRO, and MAX.</p>
             * 
             * <strong>example:</strong>
             * <p>FREE</p>
             */
            public Builder seatTier(String seatTier) {
                this.seatTier = seatTier;
                return this;
            }

            public Concurrency build() {
                return new Concurrency(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTranslationTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTranslationTasksResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CompleteTime")
        private String completeTime;

        @com.aliyun.core.annotation.NameInMap("CostCredits")
        private Double costCredits;

        @com.aliyun.core.annotation.NameInMap("CostTime")
        private Long costTime;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("CreatorName")
        private String creatorName;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("FailureCode")
        private String failureCode;

        @com.aliyun.core.annotation.NameInMap("FileFormat")
        private String fileFormat;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("OrgId")
        private String orgId;

        @com.aliyun.core.annotation.NameInMap("OriginalFileName")
        private String originalFileName;

        @com.aliyun.core.annotation.NameInMap("PageCount")
        private Long pageCount;

        @com.aliyun.core.annotation.NameInMap("Progress")
        private Integer progress;

        @com.aliyun.core.annotation.NameInMap("SourceLanguage")
        private String sourceLanguage;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetLanguage")
        private String targetLanguage;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TaskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("WordCount")
        private Long wordCount;

        @com.aliyun.core.annotation.NameInMap("WorkSpaceId")
        private String workSpaceId;

        private List(Builder builder) {
            this.completeTime = builder.completeTime;
            this.costCredits = builder.costCredits;
            this.costTime = builder.costTime;
            this.creator = builder.creator;
            this.creatorName = builder.creatorName;
            this.errorMessage = builder.errorMessage;
            this.failureCode = builder.failureCode;
            this.fileFormat = builder.fileFormat;
            this.fileName = builder.fileName;
            this.gmtCreate = builder.gmtCreate;
            this.orgId = builder.orgId;
            this.originalFileName = builder.originalFileName;
            this.pageCount = builder.pageCount;
            this.progress = builder.progress;
            this.sourceLanguage = builder.sourceLanguage;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.targetLanguage = builder.targetLanguage;
            this.taskId = builder.taskId;
            this.taskType = builder.taskType;
            this.template = builder.template;
            this.wordCount = builder.wordCount;
            this.workSpaceId = builder.workSpaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return completeTime
         */
        public String getCompleteTime() {
            return this.completeTime;
        }

        /**
         * @return costCredits
         */
        public Double getCostCredits() {
            return this.costCredits;
        }

        /**
         * @return costTime
         */
        public Long getCostTime() {
            return this.costTime;
        }

        /**
         * @return creator
         */
        public String getCreator() {
            return this.creator;
        }

        /**
         * @return creatorName
         */
        public String getCreatorName() {
            return this.creatorName;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return failureCode
         */
        public String getFailureCode() {
            return this.failureCode;
        }

        /**
         * @return fileFormat
         */
        public String getFileFormat() {
            return this.fileFormat;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return orgId
         */
        public String getOrgId() {
            return this.orgId;
        }

        /**
         * @return originalFileName
         */
        public String getOriginalFileName() {
            return this.originalFileName;
        }

        /**
         * @return pageCount
         */
        public Long getPageCount() {
            return this.pageCount;
        }

        /**
         * @return progress
         */
        public Integer getProgress() {
            return this.progress;
        }

        /**
         * @return sourceLanguage
         */
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetLanguage
         */
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return wordCount
         */
        public Long getWordCount() {
            return this.wordCount;
        }

        /**
         * @return workSpaceId
         */
        public String getWorkSpaceId() {
            return this.workSpaceId;
        }

        public static final class Builder {
            private String completeTime; 
            private Double costCredits; 
            private Long costTime; 
            private String creator; 
            private String creatorName; 
            private String errorMessage; 
            private String failureCode; 
            private String fileFormat; 
            private String fileName; 
            private String gmtCreate; 
            private String orgId; 
            private String originalFileName; 
            private Long pageCount; 
            private Integer progress; 
            private String sourceLanguage; 
            private String startTime; 
            private String status; 
            private String targetLanguage; 
            private String taskId; 
            private String taskType; 
            private String template; 
            private Long wordCount; 
            private String workSpaceId; 

            private Builder() {
            } 

            private Builder(List model) {
                this.completeTime = model.completeTime;
                this.costCredits = model.costCredits;
                this.costTime = model.costTime;
                this.creator = model.creator;
                this.creatorName = model.creatorName;
                this.errorMessage = model.errorMessage;
                this.failureCode = model.failureCode;
                this.fileFormat = model.fileFormat;
                this.fileName = model.fileName;
                this.gmtCreate = model.gmtCreate;
                this.orgId = model.orgId;
                this.originalFileName = model.originalFileName;
                this.pageCount = model.pageCount;
                this.progress = model.progress;
                this.sourceLanguage = model.sourceLanguage;
                this.startTime = model.startTime;
                this.status = model.status;
                this.targetLanguage = model.targetLanguage;
                this.taskId = model.taskId;
                this.taskType = model.taskType;
                this.template = model.template;
                this.wordCount = model.wordCount;
                this.workSpaceId = model.workSpaceId;
            } 

            /**
             * <p>The time when the task was completed. The value is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1782459562000</p>
             */
            public Builder completeTime(String completeTime) {
                this.completeTime = completeTime;
                return this;
            }

            /**
             * <p>The number of credits consumed by the task.</p>
             * 
             * <strong>example:</strong>
             * <p>81.2992</p>
             */
            public Builder costCredits(Double costCredits) {
                this.costCredits = costCredits;
                return this;
            }

            /**
             * <p>The time consumed by the task, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>196</p>
             */
            public Builder costTime(Long costTime) {
                this.costTime = costTime;
                return this;
            }

            /**
             * <p>The ID of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>acc_93****c936</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The name of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:tes_account@test.com">tes_account@test.com</a></p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The error message returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>device offline</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The failure code. This parameter has a value only when the task is blocked because no human voice is detected. Valid value: VIDEO_NO_SPEECH.</p>
             * 
             * <strong>example:</strong>
             * <p>VIDEO_NO_SPEECH</p>
             */
            public Builder failureCode(String failureCode) {
                this.failureCode = failureCode;
                return this;
            }

            /**
             * <p>The parsed file format.</p>
             * 
             * <strong>example:</strong>
             * <p>PPTX</p>
             */
            public Builder fileFormat(String fileFormat) {
                this.fileFormat = fileFormat;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>translated_a_file.pptx</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The time when the task was created. The value is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1782459562000</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The ID of the organization.</p>
             * 
             * <strong>example:</strong>
             * <p>org_c6******cdc2ce7</p>
             */
            public Builder orgId(String orgId) {
                this.orgId = orgId;
                return this;
            }

            /**
             * <p>The address of the source file.</p>
             * 
             * <strong>example:</strong>
             * <p>translated_a_file.pptx</p>
             */
            public Builder originalFileName(String originalFileName) {
                this.originalFileName = originalFileName;
                return this;
            }

            /**
             * <p>The page count of the uploaded file.</p>
             * 
             * <strong>example:</strong>
             * <p>21</p>
             */
            public Builder pageCount(Long pageCount) {
                this.pageCount = pageCount;
                return this;
            }

            /**
             * <p>The progress of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>61</p>
             */
            public Builder progress(Integer progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The language of the source file.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder sourceLanguage(String sourceLanguage) {
                this.sourceLanguage = sourceLanguage;
                return this;
            }

            /**
             * <p>The start time of the task. The value is a 13-digit timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1782459562000</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status of the task. Valid values:</p>
             * <ul>
             * <li>CANCELLED: The task is canceled.</li>
             * <li>COMPLETED: The task is completed.</li>
             * <li>FAILED: The task failed.</li>
             * <li>PROCESSING: The task is being processed.</li>
             * <li>PENDING: The task is pending.</li>
             * <li>ANALYZED: The task is analyzed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CANCELLED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The target language.</p>
             * 
             * <strong>example:</strong>
             * <p>en</p>
             */
            public Builder targetLanguage(String targetLanguage) {
                this.targetLanguage = targetLanguage;
                return this;
            }

            /**
             * <p>The ID of the translation task.</p>
             * 
             * <strong>example:</strong>
             * <p>f9c35b0453b</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The type of the task. Valid values:</p>
             * <ul>
             * <li>DOCUMENT: Document.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DOCUMENT</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The translation template. Valid values:</p>
             * <ul>
             * <li>common: General.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>common</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The word count of the uploaded file.</p>
             * 
             * <strong>example:</strong>
             * <p>1600</p>
             */
            public Builder wordCount(Long wordCount) {
                this.wordCount = wordCount;
                return this;
            }

            /**
             * <p>The ID of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>6458351*****0cc5</p>
             */
            public Builder workSpaceId(String workSpaceId) {
                this.workSpaceId = workSpaceId;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTranslationTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListTranslationTasksResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Concurrency")
        private Concurrency concurrency;

        @com.aliyun.core.annotation.NameInMap("List")
        private java.util.List<List> list;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private Data(Builder builder) {
            this.concurrency = builder.concurrency;
            this.list = builder.list;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return concurrency
         */
        public Concurrency getConcurrency() {
            return this.concurrency;
        }

        /**
         * @return list
         */
        public java.util.List<List> getList() {
            return this.list;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Concurrency concurrency; 
            private java.util.List<List> list; 
            private Integer maxResults; 
            private String nextToken; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.concurrency = model.concurrency;
                this.list = model.list;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.total = model.total;
            } 

            /**
             * <p>The concurrent usage of the current member. This parameter is returned only when UseNewCommercialFlow is set to true.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;SeatTier&quot;:&quot;FREE&quot;,&quot;Categories&quot;:[{&quot;Type&quot;:&quot;OFFICE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:1}]}</p>
             */
            public Builder concurrency(Concurrency concurrency) {
                this.concurrency = concurrency;
                return this;
            }

            /**
             * <p>The data list.</p>
             */
            public Builder list(java.util.List<List> list) {
                this.list = list;
                return this;
            }

            /**
             * <p>The maximum number of results to return per query when you use the NextToken parameter for pagination.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The token for the next query. Valid values:</p>
             * <ul>
             * <li>If <strong>NextToken</strong> is empty, no next query is available.</li>
             * <li>If <strong>NextToken</strong> returns a value, the value is the token for the next query.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AAAAAVpfrV4aVmra0dxbtRB74lmSGzegoejeIqxIET/WdX50</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
